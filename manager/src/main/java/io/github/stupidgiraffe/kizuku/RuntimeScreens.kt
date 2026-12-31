package io.github.stupidgiraffe.kizuku

import android.content.Context
import android.content.Intent
import android.content.pm.ApplicationInfo
import android.net.Uri
import android.os.Bundle
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.Add
import androidx.compose.material.icons.outlined.Close
import androidx.compose.material.icons.outlined.Refresh
import androidx.compose.material.icons.outlined.Search
import androidx.compose.ui.Alignment
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.unit.dp
import io.github.stupidgiraffe.kizuku.api.IKizukuService
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import org.json.JSONArray
import java.io.ByteArrayOutputStream

private fun runtime(): IKizukuService = checkNotNull(CoreConnection.service) { "Start Kizuku first." }

@Composable
internal fun RuntimeScreen(state: CoreState, modules: Boolean, selectModules: (Boolean) -> Unit) {
    val status = state.status
    val host = CoreConnection.service
    val ready = host != null && status?.getBoolean("axeron_runtime") == true && !state.safeMode
    val role = status?.getString("transport").orEmpty()
    val context = LocalContext.current
    val header: @Composable () -> Unit = {
        Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
            Row(horizontalArrangement = Arrangement.spacedBy(8.dp), verticalAlignment = Alignment.CenterVertically) {
                FilterChip(selected = !modules, onClick = { selectModules(false) }, label = { Text("Shell") })
                FilterChip(selected = modules, onClick = { selectModules(true) }, label = { Text("Modules") })
                if (ready) Text(role, modifier = Modifier.weight(1f), color = MaterialTheme.colorScheme.primary,
                    style = MaterialTheme.typography.labelLarge, textAlign = TextAlign.End)
            }
            Text(when {
                ready -> "Commands and modules run with $role privileges."
                state.safeMode -> "Safe Mode has suspended commands and modules."
                status == null || host == null -> "Start Kizuku on Home to use the runtime."
                else -> status.getString("runtime_error") ?: "The host cannot start the runtime."
            }, color = MaterialTheme.colorScheme.onSurfaceVariant, style = MaterialTheme.typography.bodyMedium)
        }
    }
    if (!modules) {
        Column(Modifier.fillMaxSize().verticalScroll(rememberScrollState()),
            verticalArrangement = Arrangement.spacedBy(14.dp)) {
            header()
            Button(enabled = ready, onClick = { context.startActivity(Intent(context, TerminalActivity::class.java)) }) {
                Text("Open interactive terminal")
            }
            ShellPanel(ready)
        }
    } else if (ready) {
        key(host.asBinder(), status.getInt("uid"), status.getInt("pid")) {
            PluginsPanel(host, status.getInt("uid"), role, header)
        }
    } else header()
}

@Composable
private fun ShellPanel(ready: Boolean) {
    val context = LocalContext.current
    val scope = rememberCoroutineScope()
    val prefs = remember { context.getSharedPreferences("runtime_commands", Context.MODE_PRIVATE) }
    var command by rememberSaveable { mutableStateOf("") }
    var saved by remember {
        val json = JSONArray(prefs.getString("commands", "[]"))
        mutableStateOf(List(json.length()) { json.getString(it) })
    }
    var output by remember { mutableStateOf<Bundle?>(null) }
    var message by remember { mutableStateOf<String?>(null) }
    var busy by remember { mutableStateOf(false) }
    val script = rememberLauncherForActivityResult(ActivityResultContracts.OpenDocument()) { uri ->
        if (uri != null) scope.launch {
            try {
                command = withContext(Dispatchers.IO) {
                    requireNotNull(context.contentResolver.openInputStream(uri)).use { input ->
                        val buffer = ByteArray(4096)
                        val bytes = ByteArrayOutputStream()
                        while (true) {
                            val read = input.read(buffer)
                            if (read < 0) break
                            require(bytes.size() + read <= 32768) { "The script exceeds 32 KiB." }
                            bytes.write(buffer, 0, read)
                        }
                        bytes.toString("UTF-8")
                    }
                }
                message = "Script loaded. Review it before running."
            } catch (failure: Exception) {
                if (failure is CancellationException) throw failure
                message = failure.message ?: "Cannot read script."
            }
        }
    }
    fun save(values: List<String>) {
        if (prefs.edit().putString("commands", JSONArray(values).toString()).commit()) saved = values
        else message = "Cannot save commands."
    }
    OutlinedTextField(value = command, onValueChange = { command = it.take(32768) }, label = { Text("Command or script") },
        minLines = 3, maxLines = 8, modifier = Modifier.fillMaxWidth())
    Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
        Button(enabled = ready && !busy && command.isNotBlank(), onClick = {
            val submitted = command
            busy = true; message = null
            scope.launch {
                try { output = withContext(Dispatchers.IO) { runtime().runtimeCommand(submitted) } }
                catch (failure: Exception) {
                    if (failure is CancellationException) throw failure
                    message = failure.message ?: "Command failed."
                } finally { busy = false }
            }
        }) { Text("Run command") }
        OutlinedButton(onClick = { script.launch(arrayOf("text/*", "application/octet-stream")) }) { Text("Load script") }
    }
    TextButton(enabled = command.isNotBlank() && command !in saved,
        onClick = { save((listOf(command) + saved).take(30)) }) { Text("Save command") }
    if (busy) LinearProgressIndicator(Modifier.fillMaxWidth())
    message?.let { Text(it) }
    output?.let { RuntimeOutput(it) }
    if (saved.isNotEmpty()) Text("Saved commands", style = MaterialTheme.typography.titleMedium)
    for (entry in saved) Row(Modifier.fillMaxWidth()) {
        TextButton(onClick = { command = entry }, modifier = Modifier.weight(1f)) { Text(entry.lineSequence().first().take(80), maxLines = 1) }
        TextButton(onClick = { save(saved - entry) }) { Text("Remove") }
    }
}

@Composable
private fun PluginsPanel(host: IKizukuService, uid: Int, role: String, header: @Composable () -> Unit) {
    val context = LocalContext.current
    val scope = rememberCoroutineScope()
    var plugins by remember { mutableStateOf(emptyList<Bundle>()) }
    var busy by remember { mutableStateOf(false) }
    var loaded by remember { mutableStateOf(false) }
    var message by remember { mutableStateOf<String?>(null) }
    var result by remember { mutableStateOf<Bundle?>(null) }
    var archive by remember { mutableStateOf<Uri?>(null) }
    var remove by remember { mutableStateOf<String?>(null) }
    var webShell by remember { mutableStateOf<String?>(null) }
    var background by remember { mutableStateOf<String?>(null) }
    var log by remember { mutableStateOf<String?>(null) }
    var query by rememberSaveable { mutableStateOf("") }
    var filter by rememberSaveable { mutableStateOf("All") }
    val choose = rememberLauncherForActivityResult(ActivityResultContracts.OpenDocument()) { archive = it }

    fun openWeb(id: String, shell: Boolean) {
        context.startActivity(Intent(context, PluginWebActivity::class.java)
            .putExtra("plugin", id).putExtra("shell", shell).putExtra("expectedUid", uid))
    }
    fun operate(work: () -> Bundle? = { null }) {
        if (busy) return
        busy = true
        message = null
        scope.launch {
            try {
                val response = withContext(Dispatchers.IO) {
                    check(CoreConnection.service === host && host.status().getInt("uid", -1) == uid) {
                        "Host changed. Review the module again."
                    }
                    work()
                }
                if (response?.containsKey("exit") == true) result = response
                response?.getString("module_log")?.let { log = it }
                response?.getString("startup_error")?.let { message = "Installed but disabled after startup failed. $it" }
                response?.getString("warning")?.let { message = it }
                if (response?.containsKey("updated") == true) {
                    filter = "All"
                    query = ""
                }
            } catch (failure: Exception) {
                if (failure is CancellationException) throw failure
                message = failure.message ?: "Module operation failed."
            }
            try {
                plugins = withContext(Dispatchers.IO) {
                    host.runtimePlugins().sortedBy { it.getString("name").orEmpty().lowercase() }
                }
                loaded = true
            } catch (failure: Exception) {
                if (failure is CancellationException) throw failure
                plugins = emptyList()
                loaded = false
                message = listOfNotNull(message, "Cannot refresh modules. Try again.").joinToString("\n")
            } finally { busy = false }
        }
    }
    fun control(id: String, action: String) = operate { host.controlRuntimePlugin(id, action) }
    LaunchedEffect(host) { operate() }

    val visible = remember(plugins, query, filter) {
        val needle = query.trim()
        plugins.filter { row ->
            val matches = when (filter) {
                "Enabled" -> row.getBoolean("enabled")
                "Disabled" -> !row.getBoolean("enabled") && !row.containsKey("error")
                "Has WebUI" -> row.getBoolean("webui")
                else -> true
            }
            matches && (needle.isEmpty() || listOf("name", "id", "author", "description", "format").any {
                row.getString(it).orEmpty().contains(needle, ignoreCase = true)
            })
        }
    }
    LazyColumn(Modifier.fillMaxSize(), verticalArrangement = Arrangement.spacedBy(12.dp)) {
        item { header() }
        item {
            Row(Modifier.fillMaxWidth(), verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                Button(onClick = { choose.launch(arrayOf("application/zip", "application/octet-stream")) },
                    enabled = !busy, modifier = Modifier.weight(1f)) {
                    Icon(Icons.Outlined.Add, null)
                    Spacer(Modifier.width(6.dp))
                    Text("Install module ZIP")
                }
                OutlinedIconButton(onClick = { operate() }, enabled = !busy) {
                    Icon(Icons.Outlined.Refresh, "Refresh module status")
                }
            }
        }
        if (busy) item { LinearProgressIndicator(Modifier.fillMaxWidth()) }
        message?.let { notice -> item { Text(notice, color = MaterialTheme.colorScheme.error) } }
        if (loaded && plugins.isEmpty()) item {
            Text("No $role modules yet", style = MaterialTheme.typography.titleMedium)
            Text("Choose an Axeron or Shevery ZIP. Root and ADB keep separate libraries.",
                color = MaterialTheme.colorScheme.onSurfaceVariant)
        }
        if (plugins.isNotEmpty()) {
            item {
                OutlinedTextField(value = query, onValueChange = { query = it }, singleLine = true,
                    label = { Text("Search modules") },
                    leadingIcon = { Icon(Icons.Outlined.Search, null) },
                    trailingIcon = {
                        if (query.isNotEmpty()) IconButton(onClick = { query = "" }) {
                            Icon(Icons.Outlined.Close, "Clear search")
                        }
                    }, modifier = Modifier.fillMaxWidth())
                Row(Modifier.horizontalScroll(rememberScrollState()), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    for (option in listOf("All", "Enabled", "Disabled", "Has WebUI")) {
                        FilterChip(selected = filter == option, onClick = { filter = option }, label = { Text(option) })
                    }
                }
            }
            if (visible.isEmpty()) item {
                Text("No matching modules.")
                TextButton(onClick = { query = ""; filter = "All" }) { Text("Clear filters") }
            }
        }
        items(visible, key = { it.getString("id").orEmpty() }) { plugin ->
            val id = plugin.getString("id").orEmpty()
            val shevery = plugin.getString("format") == "shevery"
            ModuleCard(plugin, busy, control = { control(id, it) },
                open = {
                    if (!shevery || plugin.getBoolean("declares_shell")) webShell = id
                    else openWeb(id, false)
                },
                shortcut = {
                    runCatching { pinPluginShortcut(context, plugin) }
                        .onFailure { message = it.message ?: "Could not create the shortcut." }
                },
                requestBackground = { background = id }, uninstall = { remove = id })
        }
    }

    result?.let { output ->
        AlertDialog(onDismissRequest = { result = null }, title = { Text("Module output") },
            text = { RuntimeOutput(output) },
            confirmButton = { TextButton(onClick = { result = null }) { Text("Close") } })
    }
    archive?.let { uri ->
        ConfirmRuntime("Install module?", "Only install ZIPs you trust. The installer and scripts can run with $role privileges.", {
            archive = null
            operate { requireNotNull(context.contentResolver.openFileDescriptor(uri, "r")).use { host.installRuntimePlugin(it) } }
        }) { archive = null }
    }
    remove?.let { id ->
        ConfirmRuntime("Uninstall $id?", "Stops the module and removes its files. Axeron plugins may also run an uninstall script.", {
            remove = null
            control(id, "remove")
        }) { remove = null }
    }
    webShell?.let { id ->
        val name = plugins.firstOrNull { it.getString("id") == id }?.getString("name").orEmpty().ifBlank { id }
        AlertDialog(
            onDismissRequest = { webShell = null },
            title = { ProtectPermissionDialog(); Text("Open WebUI") },
            text = {
                Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    Text(name, style = MaterialTheme.typography.titleMedium, maxLines = 2, overflow = TextOverflow.Ellipsis)
                    if (name != id) Text(id, style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant)
                    Text("Allow this module to run commands with $role privileges? Some controls may be unavailable in read-only mode.")
                }
            },
            confirmButton = { TextButton(onClick = { webShell = null; openWeb(id, false) }) { Text("Open read-only") } },
            dismissButton = { TextButton(onClick = { webShell = null; openWeb(id, true) }) { Text("Allow this session") } },
        )
    }
    background?.let { id ->
        ConfirmRuntime("Start $id in the background?", "Its service script runs now and once when this host connects. Updating the module clears this permission.", {
            background = null
            control(id, "background-on")
        }) { background = null }
    }
    log?.let { lines ->
        AlertDialog(
            onDismissRequest = { log = null },
            title = { Text("Module log") },
            text = {
                Text(lines, modifier = Modifier.heightIn(max = 340.dp).verticalScroll(rememberScrollState()), fontFamily = FontFamily.Monospace)
            },
            confirmButton = { TextButton(onClick = { log = null }) { Text("Close") } },
        )
    }
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
private fun ModuleCard(
    plugin: Bundle, busy: Boolean, control: (String) -> Unit, open: () -> Unit,
    shortcut: () -> Unit, requestBackground: () -> Unit, uninstall: () -> Unit,
) {
    val id = plugin.getString("id").orEmpty()
    val enabled = plugin.getBoolean("enabled")
    val valid = !plugin.containsKey("error")
    val shevery = plugin.getString("format") == "shevery"
    val hasService = plugin.getBoolean("service")
    val hasWeb = plugin.getBoolean("webui")
    val name = plugin.getString("name").orEmpty().ifBlank { id }
    var expanded by rememberSaveable { mutableStateOf(false) }
    Card(Modifier.fillMaxWidth(), shape = RoundedCornerShape(22.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceContainer)) {
        Column(Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) {
            Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                Column(Modifier.weight(1f)) {
                    Text(name, style = MaterialTheme.typography.titleMedium)
                    if (valid) Text(listOf(if (shevery) "Shevery" else "Axeron",
                        plugin.getString("version").orEmpty().ifBlank { "Build ${plugin.getLong("versionCode")}" },
                        if (enabled) "Enabled" else "Disabled").joinToString(" · "),
                        color = MaterialTheme.colorScheme.primary, style = MaterialTheme.typography.labelLarge)
                }
                if (valid) Switch(checked = enabled, enabled = !busy,
                    modifier = Modifier.semantics { contentDescription = "Enable $name" },
                    onCheckedChange = { control(if (it) "enable" else "disable") })
            }
            plugin.getString("description")?.takeIf(String::isNotBlank)?.let {
                Text(it, style = MaterialTheme.typography.bodyMedium, color = MaterialTheme.colorScheme.onSurfaceVariant,
                    maxLines = if (expanded) Int.MAX_VALUE else 2, overflow = TextOverflow.Ellipsis)
            }
            if (plugin.getBoolean("service_running")) Text("Service running", style = MaterialTheme.typography.labelLarge)
            if (!valid) Text(plugin.getString("error") ?: "Invalid module metadata", color = MaterialTheme.colorScheme.error)
            FlowRow(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                if (enabled && hasWeb) FilledTonalButton(onClick = open, enabled = !busy) { Text("WebUI") }
                if (enabled && plugin.getBoolean("action")) OutlinedButton(enabled = !busy,
                    onClick = { control("action") }) { Text("Run action") }
                TextButton(onClick = { expanded = !expanded }) { Text(if (expanded) "Less" else "Details") }
            }
            if (expanded) {
                HorizontalDivider()
                Text(id, fontFamily = FontFamily.Monospace, style = MaterialTheme.typography.bodySmall)
                plugin.getString("author")?.takeIf(String::isNotBlank)?.let { Text(it) }
                if (shevery && hasService) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Column(Modifier.weight(1f)) {
                            Text("Start service automatically")
                            Text("Runs once when this host connects.", style = MaterialTheme.typography.bodySmall)
                        }
                        Switch(checked = plugin.getBoolean("background"), enabled = enabled && !busy,
                            modifier = Modifier.semantics { contentDescription = "Start $name automatically" },
                            onCheckedChange = { if (it) requestBackground() else control("background-off") })
                    }
                }
                FlowRow {
                    if (enabled && hasWeb) TextButton(enabled = !busy, onClick = shortcut) { Text("Add shortcut") }
                    if (enabled && !shevery) TextButton(enabled = !busy, onClick = { control("restart") }) { Text("Restart") }
                    if (enabled && shevery && hasService) TextButton(enabled = !busy,
                        onClick = { control("run-service") }) { Text("Run service") }
                    if (hasService) TextButton(enabled = !busy, onClick = { control("service-log") }) { Text("Service log") }
                    if (plugin.getBoolean("action")) TextButton(enabled = !busy,
                        onClick = { control("action-log") }) { Text("Action log") }
                    TextButton(enabled = !busy, onClick = uninstall,
                        colors = ButtonDefaults.textButtonColors(contentColor = MaterialTheme.colorScheme.error)) {
                        Text("Uninstall")
                    }
                }
            }
        }
    }
}

@Composable
internal fun SystemSettingsTool() {
    val context = LocalContext.current
    val scope = rememberCoroutineScope()
    var table by rememberSaveable { mutableStateOf("system") }
    var key by rememberSaveable { mutableStateOf("") }
    var value by rememberSaveable { mutableStateOf("") }
    var pending by remember { mutableStateOf<String?>(null) }
    var busy by remember { mutableStateOf(false) }
    var output by remember { mutableStateOf<Bundle?>(null) }
    var error by remember { mutableStateOf<String?>(null) }
    fun execute(operation: String) {
        val requestedTable = table
        val requestedKey = key.trim()
        val requestedValue = value
        busy = true; error = null
        scope.launch {
            try {
                val result = editRuntimeSetting(context, requestedTable, requestedKey, requestedValue, operation)
                output = result
                if (operation == "get" && result.getInt("exit") == 0)
                    value = result.getString("stdout").orEmpty().trimEnd().takeUnless { it == "null" }.orEmpty()
            } catch (failure: Exception) {
                if (failure is CancellationException) throw failure
                error = failure.message ?: "Settings operation failed."
            } finally { busy = false }
        }
    }
    Text("System settings editor", style = MaterialTheme.typography.titleMedium)
    Row(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
        for (name in listOf("system", "secure", "global"))
            FilterChip(selected = table == name, onClick = { table = name }, label = { Text(name) })
    }
    OutlinedTextField(value = key, onValueChange = { key = it }, label = { Text("Key") }, singleLine = true, modifier = Modifier.fillMaxWidth())
    OutlinedTextField(value = value, onValueChange = { value = it }, label = { Text("Value") }, modifier = Modifier.fillMaxWidth())
    Row(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
        Button(enabled = !busy && key.isNotBlank(), onClick = { execute("get") }) { Text("Read") }
        OutlinedButton(enabled = !busy && key.isNotBlank(), onClick = { pending = "put" }) { Text("Write") }
        TextButton(enabled = !busy && key.isNotBlank(), onClick = { pending = "delete" }) { Text("Delete") }
    }
    pending?.let { operation ->
        ConfirmRuntime(if (operation == "put") "Write setting?" else "Delete setting?", "$table · ${key.trim()}", {
            pending = null; execute(operation)
        }) { pending = null }
    }
    error?.let { Text(it, color = MaterialTheme.colorScheme.error) }
    output?.let { RuntimeOutput(it) }
}

@Composable
internal fun InstalledAppControls(ready: Boolean) {
    val context = LocalContext.current
    val scope = rememberCoroutineScope()
    var show by remember { mutableStateOf(false) }
    var apps by remember { mutableStateOf(emptyList<ApplicationInfo>()) }
    var query by remember { mutableStateOf("") }
    var selected by remember { mutableStateOf<ApplicationInfo?>(null) }
    var busy by remember { mutableStateOf(false) }
    var message by remember { mutableStateOf<String?>(null) }
    suspend fun load() = withContext(Dispatchers.IO) {
        context.packageManager.getInstalledApplications(0).filter {
            it.flags and ApplicationInfo.FLAG_SYSTEM == 0 && it.packageName != context.packageName &&
                it.packageName != CompanionInstaller.PACKAGE
        }.sortedBy { it.packageName }
    }
    OutlinedButton(enabled = ready, onClick = { show = true; scope.launch { apps = load() } }) { Text("Enable or disable installed apps") }
    if (show) AlertDialog(onDismissRequest = { if (!busy) show = false }, title = { Text("Installed app controls") },
        text = {
            Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                OutlinedTextField(value = query, onValueChange = { query = it }, label = { Text("Search packages") }, singleLine = true)
                message?.let { Text(it) }
                Column(Modifier.heightIn(max = 280.dp).verticalScroll(rememberScrollState())) {
                    for (app in apps.filter { it.packageName.contains(query, ignoreCase = true) }) {
                        Row(Modifier.fillMaxWidth()) {
                            Text(app.packageName, modifier = Modifier.weight(1f).padding(vertical = 10.dp))
                            TextButton(enabled = !busy, onClick = { selected = app }) { Text(if (app.enabled) "Disable" else "Enable") }
                        }
                        HorizontalDivider()
                    }
                }
            }
        }, confirmButton = { TextButton(enabled = !busy, onClick = { show = false }) { Text("Done") } })
    selected?.let { app ->
        ConfirmRuntime(if (app.enabled) "Disable app?" else "Enable app?", app.packageName, {
            selected = null; busy = true
            scope.launch {
                try {
                    val result = withContext(Dispatchers.IO) { runtime().setPackageEnabled(app.packageName, !app.enabled) }
                    apps = load()
                    val actual = apps.firstOrNull { it.packageName == app.packageName }
                    message = if (result.getInt("exit") == 0 && actual?.enabled == !app.enabled) {
                        if (app.enabled) "App disabled." else "App enabled."
                    } else result.getString("stderr").orEmpty().ifBlank { "Android did not confirm the change." }
                } catch (failure: Exception) {
                    if (failure is CancellationException) throw failure
                    message = failure.message ?: "App change failed."
                } finally { busy = false }
            }
        }) { selected = null }
    }
}

@Composable
private fun ConfirmRuntime(title: String, detail: String, confirm: () -> Unit, dismiss: () -> Unit) {
    AlertDialog(onDismissRequest = dismiss, title = { ProtectPermissionDialog(); Text(title) }, text = { Text(detail) },
        confirmButton = { TextButton(onClick = confirm) { Text("Confirm") } },
        dismissButton = { TextButton(onClick = dismiss) { Text("Cancel") } })
}

@Composable
private fun RuntimeOutput(result: Bundle) {
    Card(Modifier.fillMaxWidth()) {
        Column(Modifier.padding(12.dp)) {
            Text(if (result.getBoolean("timed_out")) "Timed out" else "Exit code ${result.getInt("exit")}" +
                if (result.getBoolean("truncated")) " · output limited" else "")
            val output = listOf(result.getString("stdout"), result.getString("stderr")).filterNotNull().filter(String::isNotBlank).joinToString("\n")
            if (output.isNotBlank()) Text(output, modifier = Modifier.heightIn(max = 300.dp).verticalScroll(rememberScrollState()),
                fontFamily = FontFamily.Monospace, style = MaterialTheme.typography.bodySmall)
        }
    }
}
