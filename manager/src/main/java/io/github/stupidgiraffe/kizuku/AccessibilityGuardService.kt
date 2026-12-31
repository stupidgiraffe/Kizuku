package io.github.stupidgiraffe.kizuku

import android.app.KeyguardManager
import android.app.Notification
import android.app.NotificationChannel
import android.app.NotificationManager
import android.app.PendingIntent
import android.app.Service
import android.content.BroadcastReceiver
import android.content.ComponentName
import android.content.Context
import android.content.Intent
import android.content.IntentFilter
import android.database.ContentObserver
import android.media.AudioManager
import android.os.Build
import android.os.Handler
import android.os.IBinder
import android.os.Looper
import android.os.SystemClock
import android.os.UserManager
import android.provider.Settings
import android.view.accessibility.AccessibilityManager
import android.accessibilityservice.AccessibilityServiceInfo
import androidx.core.content.ContextCompat
import io.github.stupidgiraffe.kizuku.api.IKizukuService
import io.github.stupidgiraffe.kizuku.core.AccessibilityGuardPolicy
import kotlinx.coroutines.*
import kotlinx.coroutines.channels.Channel
import kotlinx.coroutines.flow.collect

/** User-started, event-driven observer. It never starts or upgrades the privilege host. */
class AccessibilityGuardService : Service() {
    companion object {
        internal const val CHANNEL = "accessibility_guard"
        internal const val OPEN = "io.github.stupidgiraffe.kizuku.OPEN_ACCESSIBILITY_GUARD"
        private const val PAUSE = "io.github.stupidgiraffe.kizuku.PAUSE_ACCESSIBILITY_GUARD"
        private const val ID = 317

        internal fun prepareChannel(context: Context) {
            val manager = context.getSystemService(NotificationManager::class.java)
            manager?.createNotificationChannel(NotificationChannel(CHANNEL, "Accessibility Guard", NotificationManager.IMPORTANCE_LOW))
        }

        internal fun visible(context: Context): Boolean {
            val manager = context.getSystemService(NotificationManager::class.java) ?: return false
            return manager.areNotificationsEnabled() &&
                manager.getNotificationChannel(CHANNEL)?.importance?.let { it != NotificationManager.IMPORTANCE_NONE } == true
        }

        internal fun start(context: Context) {
            prepareChannel(context)
            check(visible(context)) { "Allow Accessibility Guard notifications before starting." }
            check(GuardStore.pins(context).isNotEmpty()) { "Pin an enabled service first." }
            check(isPrimarySystemUser(context)) { "Guard requires Android's system user." }
            check(CoreConnection.service != null) { "Start Kizuku first." }
            ContextCompat.startForegroundService(context, Intent(context, AccessibilityGuardService::class.java))
        }

        internal fun pause(context: Context) {
            GuardStore.invalidate()
            GuardStore.view.value = GuardView()
            context.stopService(Intent(context, AccessibilityGuardService::class.java))
        }
    }

    private val scope = CoroutineScope(SupervisorJob() + Dispatchers.IO)
    private val events = Channel<Unit>(Channel.CONFLATED)
    private val handler = Handler(Looper.getMainLooper())
    private var started = false
    private var registered = false
    private var stateRegistered = false
    private var serviceListener: Any? = null
    private val manager get() = getSystemService(AccessibilityManager::class.java)
    private var host: IKizukuService? = null
    private var hostUid = -1
    private var generation = -1L
    private var baseline: Set<String>? = null
    private val losses = mutableMapOf<String, Long>()
    private val binding = mutableMapOf<String, Long>()
    private val review = mutableSetOf<String>()
    private var scheduled: Job? = null
    private val observer = object : ContentObserver(handler) {
        override fun onChange(selfChange: Boolean) { signal() }
    }
    private val stateListener = AccessibilityManager.AccessibilityStateChangeListener { signal() }
    private val packages = object : BroadcastReceiver() {
        override fun onReceive(context: Context, intent: Intent) {
            val packageName = intent.data?.schemeSpecificPart
            if (GuardStore.pins(context).any { ComponentName.unflattenFromString(it.component)?.packageName == packageName }) {
                GuardStore.invalidate()
                signal()
            }
        }
    }
    private val sessionEvents = object : BroadcastReceiver() {
        override fun onReceive(context: Context, intent: Intent) {
            // Lock/unlock is a gap in reliable evidence, not a reason to repair.
            GuardStore.invalidate()
            signal()
        }
    }

    private fun signal() { events.trySend(Unit) }
    override fun onBind(intent: Intent?): IBinder? = null

    override fun onStartCommand(intent: Intent?, flags: Int, startId: Int): Int {
        if (intent?.action == PAUSE) {
            pause(this)
            return START_NOT_STICKY
        }
        if (started) return START_NOT_STICKY
        prepareChannel(this)
        if (!visible(this) || !isPrimarySystemUser(this) || GuardStore.pins(this).isEmpty()) {
            stopSelf()
            return START_NOT_STICKY
        }
        try {
            startForeground(ID, notification("Starting monitor"))
            started = true
            GuardStore.view.value = GuardView(true, "Starting monitor")
            val resolver = contentResolver
            resolver.registerContentObserver(Settings.Secure.getUriFor(Settings.Secure.ENABLED_ACCESSIBILITY_SERVICES), false, observer)
            registered = true
            resolver.registerContentObserver(Settings.Secure.getUriFor(Settings.Secure.ACCESSIBILITY_ENABLED), false, observer)
            manager?.addAccessibilityStateChangeListener(stateListener)
            stateRegistered = true
            if (Build.VERSION.SDK_INT >= 33) registerServicesListener()
            ContextCompat.registerReceiver(this, packages, IntentFilter().apply {
                addAction(Intent.ACTION_PACKAGE_ADDED)
                addAction(Intent.ACTION_PACKAGE_REMOVED)
                addAction(Intent.ACTION_PACKAGE_CHANGED)
                addAction(Intent.ACTION_PACKAGE_REPLACED)
                addDataScheme("package")
            }, ContextCompat.RECEIVER_NOT_EXPORTED)
            ContextCompat.registerReceiver(this, sessionEvents, IntentFilter().apply {
                addAction(Intent.ACTION_SCREEN_OFF)
                addAction(Intent.ACTION_USER_PRESENT)
                addAction(Intent.ACTION_USER_UNLOCKED)
            }, ContextCompat.RECEIVER_NOT_EXPORTED)
            scope.launch { CoreConnection.revision.collect { signal() } }
            scope.launch { GuardStore.changes.collect { signal() } }
            scope.launch {
                signal()
                for (event in events) {
                    delay(350)
                    while (events.tryReceive().isSuccess) { /* coalesce queued signals */ }
                    try { reconcile() }
                    catch (cancelled: CancellationException) { throw cancelled }
                    catch (_: Exception) {
                        invalidateEvidence()
                        publish("Review required", emptyMap())
                    }
                }
            }
        } catch (_: Exception) {
            GuardStore.view.value = GuardView(false, "Could not start monitor")
            stopSelf()
        }
        return START_NOT_STICKY
    }

    @androidx.annotation.RequiresApi(33)
    private fun registerServicesListener() {
        val listener = AccessibilityManager.AccessibilityServicesStateChangeListener { signal() }
        serviceListener = listener
        manager?.addAccessibilityServicesStateChangeListener(mainExecutor, listener)
    }

    @androidx.annotation.RequiresApi(33)
    private fun unregisterServicesListener() {
        (serviceListener as? AccessibilityManager.AccessibilityServicesStateChangeListener)?.let {
            manager?.removeAccessibilityServicesStateChangeListener(it)
        }
    }

    private fun invalidateEvidence() {
        baseline = null
        losses.clear()
        binding.clear()
    }

    private fun eligibleNow(): Boolean =
        GuardStore.view.value.active && visible(this) &&
            getSystemService(UserManager::class.java)?.isUserUnlocked == true &&
            getSystemService(KeyguardManager::class.java)?.isDeviceLocked == false &&
            getSystemService(AudioManager::class.java)?.mode == AudioManager.MODE_NORMAL

    private fun configured(): Set<String> = Settings.Secure.getString(contentResolver,
        Settings.Secure.ENABLED_ACCESSIBILITY_SERVICES).orEmpty().split(':')
        .mapNotNull(ComponentName::unflattenFromString).map { it.flattenToShortString() }.toSet()

    private fun reported(): Set<String> =
        manager?.getEnabledAccessibilityServiceList(AccessibilityServiceInfo.FEEDBACK_ALL_MASK)
            .orEmpty().map { ComponentName(it.resolveInfo.serviceInfo.packageName, it.resolveInfo.serviceInfo.name).flattenToShortString() }.toSet()

    private suspend fun reconcile() {
        scheduled?.cancel()
        scheduled = null
        val pins = GuardStore.pins(this)
        if (pins.isEmpty() || !visible(this)) {
            withContext(Dispatchers.Main) { pause(this@AccessibilityGuardService) }
            return
        }
        val candidate = CoreConnection.service
        val status = runCatching { candidate?.status() }.getOrNull()
        val uid = status?.getInt("uid", -1) ?: -1
        val currentGeneration = GuardStore.epoch.get()
        if (candidate !== host || uid != hostUid || generation != currentGeneration) {
            invalidateEvidence()
            host = candidate
            hostUid = uid
            generation = currentGeneration
        }
        if (candidate == null || status == null || uid !in setOf(0, 2000) ||
            status.getBoolean("safe_mode") || !status.getBoolean("axeron_runtime")) {
            invalidateEvidence()
            publish("Waiting for Kizuku", emptyMap())
            return
        }
        if (!eligibleNow()) {
            invalidateEvidence()
            publish("Waiting for unlock or idle audio", emptyMap())
            return
        }
        val now = SystemClock.elapsedRealtime()
        val current = configured()
        if (current.isNotEmpty() && Settings.Secure.getInt(contentResolver, Settings.Secure.ACCESSIBILITY_ENABLED, 0) == 0) {
            invalidateEvidence()
            publish("Review required · Android accessibility is off", emptyMap())
            return
        }
        val bound = reported()
        val previous = baseline
        val missing = previous.orEmpty() - current
        val added = current - previous.orEmpty()
        val conflictingLoss = missing.isNotEmpty() && losses.keys.any { it !in missing && it !in current }
        if (added.isNotEmpty() || missing.size > 1 || conflictingLoss) {
            review.addAll(losses.keys)
            review.addAll(missing)
            losses.clear()
        }
        val details = linkedMapOf<String, String>()
        var nextCheck = Long.MAX_VALUE
        var restored = false
        for (pin in pins) {
            val enabled = pin.component in current
            val valid = GuardStore.identity(this, pin.component) == pin.fingerprint
            if (enabled) {
                losses.remove(pin.component)
                if (pin.component in bound) binding.remove(pin.component)
            } else {
                binding.remove(pin.component)
                if (previous == null || (missing.isNotEmpty() && (missing.size != 1 || added.isNotEmpty()))) {
                    review.add(pin.component)
                }
                if (pin.component in missing && missing.size == 1 && added.isEmpty() && valid &&
                    pin.component !in review) losses.putIfAbsent(pin.component, now)
            }
            val age = if (enabled) { if (pin.component in bound) 0L else now - binding.getOrPut(pin.component) { now } }
                else now - (losses[pin.component] ?: now)
            val recent = GuardStore.recentAttempt(this, pin.component, System.currentTimeMillis())
            val decision = AccessibilityGuardPolicy.decide(true, valid, previous != null && pin.component in losses,
                enabled, pin.component in bound, pin.policy == GuardPolicy.KEEP_ENABLED,
                pin.component !in review && (missing.isEmpty() || missing == setOf(pin.component)) && added.isEmpty(),
                recent, age)
            details[pin.component] = when (decision) {
                AccessibilityGuardPolicy.Decision.HEALTHY -> "Enabled · Android reports service"
                AccessibilityGuardPolicy.Decision.CHECK_BINDING -> {
                    nextCheck = minOf(nextCheck, 10_000 - age)
                    "Enabled · Checking connection"
                }
                AccessibilityGuardPolicy.Decision.UNCONFIRMED -> "Enabled · Connection unconfirmed"
                AccessibilityGuardPolicy.Decision.WAIT -> "Waiting"
                AccessibilityGuardPolicy.Decision.REVIEW -> {
                    if (!enabled || !valid) review.add(pin.component)
                    "Review required"
                }
                AccessibilityGuardPolicy.Decision.RECHECK -> {
                    nextCheck = minOf(nextCheck, 2_000 - age)
                    "Confirming loss"
                }
                AccessibilityGuardPolicy.Decision.RESTORE -> {
                    try {
                        // The shared writer repeats local comparison and verifies this exact host and identity.
                        setAccessibilityServiceEnabled(this, pin.component, true, candidate, current) {
                            check(GuardStore.epoch.get() == currentGeneration && eligibleNow())
                            check(GuardStore.pins(this).contains(pin) && GuardStore.identity(this, pin.component) == pin.fingerprint)
                            check(!GuardStore.recentAttempt(this, pin.component, System.currentTimeMillis()))
                            GuardStore.markAttempt(this, pin.component, System.currentTimeMillis())
                            check(GuardStore.epoch.get() == currentGeneration && eligibleNow())
                        }
                        restored = true
                        losses.remove(pin.component)
                        "Restored · Awaiting connection"
                    } catch (cancelled: CancellationException) { throw cancelled }
                    catch (_: Exception) {
                        review.add(pin.component)
                        "Review required · Could not confirm restoration"
                    }
                }
            }
            if (restored) break // one writer per observed snapshot
        }
        baseline = if (restored) configured() else current
        if (restored) nextCheck = minOf(nextCheck, 350)
        if (nextCheck != Long.MAX_VALUE) {
            scheduled = scope.launch { delay(nextCheck.coerceAtLeast(1)); signal() }
        }
        if (GuardStore.epoch.get() == currentGeneration) {
            val mode = if (uid == 0) "Root" else "ADB"
            val issues = details.values.count { it.startsWith("Review") }
            publish(if (issues > 0) "Monitoring · $mode · $issues need review" else "Monitoring · $mode", details)
        }
    }

    @android.annotation.SuppressLint("MissingPermission") // visible() gates monitoring and notifications
    private suspend fun publish(summary: String, details: Map<String, String>) = withContext(Dispatchers.Main) {
        if (!GuardStore.view.value.active || generation != GuardStore.epoch.get()) return@withContext
        val next = GuardView(true, summary, details)
        if (GuardStore.view.value == next) return@withContext
        GuardStore.view.value = next
        getSystemService(NotificationManager::class.java)?.notify(ID, notification(summary))
    }

    private fun notification(summary: String): Notification {
        val open = PendingIntent.getActivity(this, ID, Intent(this, MainActivity::class.java).setAction(OPEN)
            .addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP or Intent.FLAG_ACTIVITY_SINGLE_TOP),
            PendingIntent.FLAG_UPDATE_CURRENT or PendingIntent.FLAG_IMMUTABLE)
        val pause = PendingIntent.getService(this, ID + 1, Intent(this, AccessibilityGuardService::class.java).setAction(PAUSE),
            PendingIntent.FLAG_UPDATE_CURRENT or PendingIntent.FLAG_IMMUTABLE)
        return Notification.Builder(this, CHANNEL).setSmallIcon(android.R.drawable.ic_lock_idle_lock)
            .setContentTitle("Accessibility Guard").setContentText(summary).setContentIntent(open)
            .setOngoing(true).setOnlyAlertOnce(true).setShowWhen(false)
            .addAction(Notification.Action.Builder(android.graphics.drawable.Icon.createWithResource(this, android.R.drawable.ic_media_pause), "Pause", pause).build()).build()
    }

    override fun onDestroy() {
        GuardStore.invalidate()
        GuardStore.view.value = GuardView()
        scope.cancel()
        events.close()
        if (registered) contentResolver.unregisterContentObserver(observer)
        if (stateRegistered) manager?.removeAccessibilityStateChangeListener(stateListener)
        if (Build.VERSION.SDK_INT >= 33) unregisterServicesListener()
        runCatching { unregisterReceiver(packages) }
        runCatching { unregisterReceiver(sessionEvents) }
        stopForeground(STOP_FOREGROUND_REMOVE)
        super.onDestroy()
    }
}
