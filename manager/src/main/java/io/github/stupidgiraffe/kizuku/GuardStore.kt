package io.github.stupidgiraffe.kizuku

import android.content.ComponentName
import android.content.Context
import android.content.pm.ApplicationInfo
import android.content.pm.PackageManager
import io.github.stupidgiraffe.kizuku.api.AndroidIdentity
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.update
import org.json.JSONObject
import java.util.concurrent.atomic.AtomicLong

internal enum class GuardPolicy { NOTIFY, KEEP_ENABLED }
internal data class GuardPin(val component: String, val fingerprint: String, val policy: GuardPolicy)
internal data class GuardView(
    val active: Boolean = false,
    val summary: String = "Paused",
    val details: Map<String, String> = emptyMap(),
)

internal object GuardStore {
    val view = MutableStateFlow(GuardView())
    val changes = MutableStateFlow(0L)
    val epoch = AtomicLong()
    private fun prefs(context: Context) = context.getSharedPreferences("accessibility_guard", Context.MODE_PRIVATE)
    private fun changed() { epoch.incrementAndGet(); changes.update { it + 1 } }

    @Synchronized fun pins(context: Context): List<GuardPin> =
        prefs(context).all.mapNotNull { (key, value) ->
            if (!key.startsWith("pin:") || value !is String) return@mapNotNull null
            runCatching {
                val json = JSONObject(value)
                GuardPin(key.removePrefix("pin:"), json.getString("identity"), GuardPolicy.valueOf(json.getString("policy")))
            }.getOrNull()
        }.sortedBy { it.component }

    fun identity(context: Context, component: String): String? = runCatching {
        val target = requireNotNull(ComponentName.unflattenFromString(component))
        require(target.packageName != context.packageName)
        val pm = context.packageManager
        val info = pm.getServiceInfo(target, 0)
        val app = info.applicationInfo
        require(info.enabled && app.enabled && info.permission == android.Manifest.permission.BIND_ACCESSIBILITY_SERVICE)
        require(app.flags and (ApplicationInfo.FLAG_STOPPED or ApplicationInfo.FLAG_SUSPENDED) == 0)
        require(pm.getComponentEnabledSetting(target) !in setOf(
            PackageManager.COMPONENT_ENABLED_STATE_DISABLED,
            PackageManager.COMPONENT_ENABLED_STATE_DISABLED_USER,
            PackageManager.COMPONENT_ENABLED_STATE_DISABLED_UNTIL_USED))
        AndroidIdentity.resolve(pm, app.uid, target.packageName).fingerprint()
    }.getOrNull()

    @Synchronized fun pin(context: Context, component: String, policy: GuardPolicy) {
        require(isPrimarySystemUser(context))
        val canonical = requireNotNull(ComponentName.unflattenFromString(component)).flattenToShortString()
        require(readAccessibilityInventory(context).any { it.enabled && it.component == canonical }) {
            "Only an already-enabled service can be pinned."
        }
        val identity = requireNotNull(identity(context, canonical)) { "Service identity could not be verified." }
        val value = JSONObject().put("identity", identity).put("policy", policy.name).toString()
        check(prefs(context).edit().putString("pin:$canonical", value).remove("attempt:$canonical").commit())
        changed()
    }

    @Synchronized fun unpin(context: Context, component: String) {
        val canonical = ComponentName.unflattenFromString(component)?.flattenToShortString() ?: return
        if (!prefs(context).contains("pin:$canonical")) return
        check(prefs(context).edit().remove("pin:$canonical").remove("attempt:$canonical").commit())
        changed()
    }

    fun recentAttempt(context: Context, component: String, now: Long): Boolean {
        val prior = prefs(context).getLong("attempt:$component", -1L)
        return prior >= 0 && (now < prior || now - prior < 600_000L)
    }

    /** Record before dispatch so an uncertain result also consumes the one attempt. */
    @Synchronized fun markAttempt(context: Context, component: String, now: Long) {
        check(prefs(context).edit().putLong("attempt:$component", now).commit())
    }

    fun invalidate() { changed() }
}
