package io.github.stupidgiraffe.kizuku

import android.content.Intent
import android.os.Build
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.activity.SystemBarStyle
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.res.painterResource
import io.github.stupidgiraffe.kizuku.core.Capability
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.LocalClipboardManager
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.AnnotatedString
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.compose.LifecycleEventEffect

private val Ink: Color @Composable get() = MaterialTheme.colorScheme.background
private val Panel: Color @Composable get() = MaterialTheme.colorScheme.surfaceContainer
private val Cyan: Color @Composable get() = MaterialTheme.colorScheme.primary
private val Muted: Color @Composable get() = MaterialTheme.colorScheme.onSurfaceVariant

class MainActivity : ComponentActivity() {
    private var updateNavigation by mutableIntStateOf(0)

    override fun onNewIntent(intent: Intent) {
        super.onNewIntent(intent)
        handleUpdateNotification(intent)
    }

    private fun handleUpdateNotification(intent: Intent) {
        if (intent.action == AppUpdates.OPEN_SETTINGS) {
            updateNavigation++
            AppUpdates.openedFromNotification(this)
        }
    }

    @OptIn(ExperimentalMaterial3ExpressiveApi::class)
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        handleUpdateNotification(intent)
        enableEdgeToEdge(statusBarStyle = SystemBarStyle.auto(android.graphics.Color.TRANSPARENT, android.graphics.Color.TRANSPARENT), navigationBarStyle = SystemBarStyle.auto(android.graphics.Color.TRANSPARENT, android.graphics.Color.TRANSPARENT))
        // Ordinary app navigation must not suppress user overlays (side panels, etc.).
        // Permission approval activities/dialogs opt into overlay suppression separately.
        window.decorView.filterTouchesWhenObscured = true
        setContent {
            val scheme = if (isSystemInDarkTheme()) darkColorScheme(
                primary = Color(0xFFAEC5FF), primaryContainer = Color(0xFF233D77),
                background = Color(0xFF11131B), surface = Color(0xFF11131B),
                surfaceContainer = Color(0xFF1E2230),
            ) else lightColorScheme(
                primary = Color(0xFF31569E), primaryContainer = Color(0xFFDCE6FF),
                background = Color(0xFFF7F8FF), surface = Color(0xFFF7F8FF),
                surfaceContainer = Color(0xFFEAEDF8),
            )
            MaterialExpressiveTheme(colorScheme = scheme, motionScheme = MotionScheme.expressive(),
                shapes = Shapes(medium = RoundedCornerShape(16.dp), large = RoundedCornerShape(24.dp))) {
                CommandCenter(updateNavigation)
            }
        }
    }
}

private enum class Destination(val title: String, val heading: String, val icon: ImageVector) {
    Core("Home", "Kizuku", Icons.Outlined.Shield),
    Apps("Apps", "Application manager", Icons.Outlined.Apps),
    Runtime("Runtime", "Axeron runtime", Icons.Outlined.Terminal),
    Labs("Labs", "Labs", Icons.Outlined.Science),
    Settings("Settings", "Settings", Icons.Outlined.Tune),
}

@Composable private fun CommandCenter(updateNavigation: Int, controller: ActivationController = ActivationController.get(LocalContext.current)) {
    val state by controller.state.collectAsStateWithLifecycle()
    var modules by rememberSaveable { mutableStateOf(false) }
    var tab by rememberSaveable { mutableStateOf(Destination.Core) }
    LaunchedEffect(updateNavigation) {
        if (updateNavigation > 0) tab = Destination.Settings
    }
    LifecycleEventEffect(Lifecycle.Event.ON_RESUME) { CoreConnection.changed() }
    BoxWithConstraints(Modifier.fillMaxSize()) {
        val wide = maxWidth >= 760.dp
        Scaffold(containerColor = Ink, bottomBar = {
            if (!wide) NavigationBar(containerColor = Panel) {
                Destination.entries.forEach { item ->
                    NavigationBarItem(selected = tab == item, onClick = { tab = item },
                        icon = { Icon(item.icon, null) }, label = { Text(item.title) })
                }
            }
        }) { padding ->
            Row(Modifier.fillMaxSize().padding(padding)) {
                if (wide) NavigationRail(containerColor = Panel) {
                    Destination.entries.forEach { item ->
                        NavigationRailItem(selected = tab == item, onClick = { tab = item },
                            icon = { Icon(item.icon, null) }, label = { Text(item.title) })
                    }
                }
                Box(Modifier.weight(1f).fillMaxHeight(), contentAlignment = Alignment.TopCenter) {
                    val scroll = rememberScrollState()
                    LaunchedEffect(tab) { scroll.scrollTo(0) }
                    Column(
                        Modifier.widthIn(max = 780.dp).fillMaxWidth().then(
                            if (tab == Destination.Apps || tab == Destination.Runtime) Modifier.fillMaxHeight() else Modifier.verticalScroll(scroll)
                        ).padding(horizontal = if (wide) 28.dp else 18.dp).padding(vertical = 14.dp),
                        verticalArrangement = Arrangement.spacedBy(16.dp),
                    ) {
                        Text(tab.heading, style = MaterialTheme.typography.headlineLarge, fontWeight = FontWeight.SemiBold)
                        state.message?.let { Text(it, color = MaterialTheme.colorScheme.error, style = MaterialTheme.typography.bodyMedium) }
                        when (tab) {
                            Destination.Core -> CoreScreen(state, controller,
                                navigate = { modules = false; tab = it },
                                openModules = { modules = true; tab = Destination.Runtime })
                            Destination.Apps -> Box(Modifier.weight(1f)) {
                                AppsManagementScreen(state, controller) { InstalledAppControls(state.status?.getBoolean("axeron_runtime") == true) }
                            }
                            Destination.Runtime -> RuntimeScreen(state, modules) { modules = it }
                            Destination.Labs -> LabsScreen(controller) {
                                if (state.status?.getBoolean("axeron_runtime") == true) Glass { SystemSettingsTool() }
                                NativeDiagnosticsPermissions(state, controller)
                                DeviceOwnerPanel()
                            }
                            Destination.Settings -> SettingsScreen(state, controller)
                        }
                    }
                }
            }
        }
    }
}

@Composable private fun Glass(content: @Composable ColumnScope.() -> Unit) {
    Surface(shape = RoundedCornerShape(28.dp), color = Panel, border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant)) {
        Column(Modifier.fillMaxWidth().padding(20.dp), verticalArrangement = Arrangement.spacedBy(14.dp), content = content)
    }
}

@Composable private fun CoreScreen(
    state: CoreState, controller: ActivationController,
    navigate: (Destination) -> Unit, openModules: () -> Unit,
) {
    val clipboard = LocalClipboardManager.current
    val context = LocalContext.current
    val companionChanges by CompanionInstaller.changes.collectAsStateWithLifecycle()
    val companion = remember(companionChanges, state.apps) { CompanionInstaller.packageState(context) }
    var showAdb by remember { mutableStateOf(false) }
    var showAdbControls by remember { mutableStateOf(false) }
    val status = state.status
    val live = status != null && !state.safeMode
    val canRun = live && status?.getBoolean("axeron_runtime") == true
    fun accessCount(scope: Long): String {
        if (!state.appsLoaded || state.liveAppsUnavailable || state.unverifiedApps > 0) return "Review access"
        val count = state.apps.count { it.getLong("granted") and scope != 0L }
        return when (count) {
            0 -> "No authorized apps"
            1 -> "1 authorized app"
            else -> "$count authorized apps"
        }
    }

    // Keep the service state separate from the availability of each API.
    Column(Modifier.fillMaxWidth().background(
        Brush.linearGradient(listOf(Color(0xFF102451), Color(0xFF223F98), Color(0xFF493D9E))),
        RoundedCornerShape(28.dp)
    ).padding(20.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            Column(Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(4.dp)) {
                Text(if (status == null) "Kizuku service" else
                    "${status.getString("transport")}  ·  UID ${status.getInt("uid")}",
                    style = MaterialTheme.typography.labelLarge, color = Color(0xFFBDE6FF))
                Text(state.phase, color = Color.White, style = MaterialTheme.typography.headlineSmall,
                    fontWeight = FontWeight.SemiBold)
            }
            Box(Modifier.size(68.dp)) {
                Image(painterResource(R.drawable.ic_kizuku_art), null, Modifier.requiredSize(114.dp))
            }
        }
        if (state.safeMode) Text("Safe Mode is on. Client access and modules are paused.",
            color = Color.White, style = MaterialTheme.typography.bodyMedium)
        if (status != null) {
            HorizontalDivider(color = Color.White.copy(alpha = 0.22f))
            Row(Modifier.fillMaxWidth(), verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween) {
                Text("Android ${Build.VERSION.RELEASE}  ·  API ${Build.VERSION.SDK_INT}",
                    modifier = Modifier.weight(1f), style = MaterialTheme.typography.bodySmall, color = Color.White)
                TextButton(onClick = controller::stop) { Text("Stop service", color = Color.White) }
            }
        }
    }
    if (status != null) {
        Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
            HomeRoute(Icons.Outlined.Apps, "Shizuku", when {
                companion.conflict -> "Package conflict · Open Settings"
                !companion.installed -> "Set up the compatibility companion"
                companion.updateAvailable -> "Update the companion in Settings"
                !live -> "Access paused"
                else -> accessCount(Capability.SHIZUKU)
            }) {
                navigate(if (!companion.installed || companion.updateAvailable) Destination.Settings else Destination.Apps)
            }
            HomeRoute(Icons.Outlined.Terminal, "Axeron", when {
                !live -> "Runtime paused"
                !canRun -> status.getString("runtime_error") ?: "Runtime unavailable"
                else -> accessCount(Capability.AXERON) + " · Open shell"
            }) { navigate(Destination.Runtime) }
            if (canRun) HomeRoute(Icons.Outlined.Extension, "Modules", "Axeron and Shevery · Install or manage") {
                openModules()
            }
        }
    } else Glass {
        Text("Activate Kizuku", style = MaterialTheme.typography.titleMedium)
        Button(onClick = { showAdbControls = true }, enabled = !state.busy && state.status == null, modifier = Modifier.fillMaxWidth().heightIn(min = 52.dp)) { Text("Wireless ADB / TCP") }
        Button(onClick = { controller.startRoot() }, enabled = !state.busy && state.status == null, modifier = Modifier.fillMaxWidth().heightIn(min = 52.dp)) {
            if (state.busy) CircularProgressIndicator(Modifier.size(20.dp), strokeWidth = 2.dp)
            else { Icon(Icons.Outlined.Bolt, null); Spacer(Modifier.width(8.dp)); Text("Start with root") }
        }
        OutlinedButton(onClick = { showAdb = true }, modifier = Modifier.fillMaxWidth().heightIn(min = 48.dp)) { Text("Start from a computer") }
        Text("Pair or reconnect over Wi-Fi, or start with a computer or custom TCP port.", color = Muted, style = MaterialTheme.typography.bodySmall)
        if (state.busy) OutlinedButton(onClick = controller::cancelActivation) { Text("Cancel activation") }
    }
    if (showAdbControls) AdbControls(controller) { showAdbControls = false }
    if (showAdb) AlertDialog(onDismissRequest = { showAdb = false }, title = { Text("Computer ADB activation") }, text = {
        Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
            Text("Connect a computer with USB debugging enabled, then run:")
            Text(ActivationController.pcCommand, style = MaterialTheme.typography.bodySmall)
            Text("The core runs as Android shell (UID 2000).", color = Muted)
        }
    }, confirmButton = { TextButton(onClick = { clipboard.setText(AnnotatedString(ActivationController.pcCommand)); showAdb = false }) { Text("Copy command") } })
}

@Composable private fun HomeRoute(icon: ImageVector, title: String, detail: String, open: () -> Unit) {
    Surface(onClick = open, shape = RoundedCornerShape(18.dp), color = Panel) {
        Row(Modifier.fillMaxWidth().padding(18.dp), verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(16.dp)) {
            Icon(icon, null, tint = Cyan)
            Column(Modifier.weight(1f)) {
                Text(title, style = MaterialTheme.typography.titleMedium)
                Text(detail, color = Muted, style = MaterialTheme.typography.bodyMedium)
            }
            Icon(Icons.Outlined.ChevronRight, null, tint = Muted)
        }
    }
}

@Composable private fun SettingsScreen(state: CoreState, controller: ActivationController) {
    var recover by remember { mutableStateOf(controller.recoveryDiagnostics().enabled) }
    CompatibilityCompanionPanel(CompanionInstaller.Kind.SHIZUKU)
    Glass { RishExport() }
    DeviceProtectionSettings()
    Glass {
        Text("Protection & recovery", style = MaterialTheme.typography.titleMedium)
        Row(verticalAlignment = Alignment.CenterVertically) {
            Column(Modifier.weight(1f)) { Text("Safe mode"); Text("Suspend access to the privilege host", color = Muted, style = MaterialTheme.typography.bodySmall) }
            Switch(checked = state.safeMode, onCheckedChange = controller::safeMode)
        }
        Row(verticalAlignment = Alignment.CenterVertically) {
            Column(Modifier.weight(1f)) { Text("Core recovery"); Text("Bounded retries for root or available Wireless ADB", color = Muted, style = MaterialTheme.typography.bodySmall) }
            Switch(checked = recover, onCheckedChange = { recover = it; controller.setRecovery(it) })
        }
        Text("No telemetry. Authorization stays on your device. Release builds use Kizuku’s permanent signing identity.", color = Muted, style = MaterialTheme.typography.bodySmall)
    }
    Glass { AutomationSettings(controller) }
    Glass { UpdateSettings() }
    Glass { ProjectLinks() }
}

@Composable
internal fun CompatibilityCompanionPanel(kind: CompanionInstaller.Kind) {
    val context = LocalContext.current
    val changes by CompanionInstaller.changes.collectAsStateWithLifecycle()
    var resumed by remember { mutableIntStateOf(0) }
    var removing by rememberSaveable { mutableStateOf(false) }
    var removalNotice by rememberSaveable { mutableStateOf<String?>(null) }
    val protectCompanion = rememberProtectedAction(DeviceProtection.Companion) { removalNotice = it }
    val remove = rememberLauncherForActivityResult(ActivityResultContracts.StartActivityForResult()) { result ->
        removing = false
        removalNotice = CompanionInstaller.removalResult(context, result.resultCode, result.data, kind)
    }
    LifecycleEventEffect(Lifecycle.Event.ON_RESUME) {
        resumed++
    }
    val companion = remember(changes, resumed) { CompanionInstaller.packageState(context, kind) }
    val installing = remember(changes, resumed) { CompanionInstaller.installing(context, kind) }
    Glass {
        Text(if (kind == CompanionInstaller.Kind.SHIZUKU) "Compatibility companion" else "Dhizuku companion", style = MaterialTheme.typography.titleMedium)
        Text(companion.text, color = Muted, style = MaterialTheme.typography.bodySmall)
        Text("The companion provides the package identity that ${kind.label} apps look for.", color = Muted, style = MaterialTheme.typography.bodySmall)
        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            Button(enabled = !installing && !removing && !companion.conflict, onClick = {
                protectCompanion {
                    removalNotice = null
                    runCatching { CompanionInstaller.install(context, kind) }.onFailure { removalNotice = it.message ?: "Install failed" }
                }
            }) { Text(if (companion.installed) { if (companion.updateAvailable) "Update" else "Reinstall" } else "Install") }
            OutlinedButton(enabled = !installing && !removing && companion.installed, onClick = {
                protectCompanion {
                    runCatching {
                        val intent = CompanionInstaller.removalIntent(context, kind)
                        removing = true
                        removalNotice = null
                        remove.launch(intent)
                    }.onFailure { removing = false; removalNotice = it.message ?: "Cannot open Android’s uninstaller." }
                }
            }) { Text("Remove") }
        }
        if (installing) {
            Text("Waiting for Android’s installation confirmation.", style = MaterialTheme.typography.bodySmall)
            TextButton(onClick = { CompanionInstaller.reset(context, kind) }) { Text("Clear install session") }
        }
        (removalNotice ?: CompanionInstaller.notice(context, kind))?.let {
            Text(it, style = MaterialTheme.typography.bodySmall)
        }
    }
}
