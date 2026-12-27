package io.github.stupidgiraffe.kizuku

import android.content.Context
import android.content.SharedPreferences
import android.os.Build
import android.view.Window
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.selection.selectable
import androidx.compose.foundation.selection.selectableGroup
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.unit.dp
import androidx.core.view.WindowCompat

internal enum class ThemeMode(val label: String) {
    SYSTEM("System default"), LIGHT("Light"), DARK("Dark");

    fun dark(system: Boolean): Boolean = when (this) {
        SYSTEM -> system
        LIGHT -> false
        DARK -> true
    }
}

internal data class Appearance(val mode: ThemeMode = ThemeMode.SYSTEM, val dynamicColors: Boolean = false)

internal object AppearancePreferences {
    fun preferences(context: Context): SharedPreferences =
        context.getSharedPreferences("appearance", Context.MODE_PRIVATE)

    fun read(context: Context): Appearance = with(preferences(context)) {
        Appearance(
            ThemeMode.entries.firstOrNull { it.name == getString("theme_mode", null) } ?: ThemeMode.SYSTEM,
            getBoolean("dynamic_colors", false),
        )
    }

    fun setMode(context: Context, mode: ThemeMode) {
        preferences(context).edit().putString("theme_mode", mode.name).apply()
    }

    fun setDynamic(context: Context, enabled: Boolean) {
        preferences(context).edit().putBoolean("dynamic_colors", enabled).apply()
    }
}

@Composable
private fun rememberAppearance(): Appearance {
    val context = LocalContext.current
    val prefs = remember(context) { AppearancePreferences.preferences(context) }
    var appearance by remember(prefs) { mutableStateOf(AppearancePreferences.read(context)) }
    DisposableEffect(prefs) {
        val listener = SharedPreferences.OnSharedPreferenceChangeListener { _, _ ->
            appearance = AppearancePreferences.read(context)
        }
        prefs.registerOnSharedPreferenceChangeListener(listener)
        appearance = AppearancePreferences.read(context)
        onDispose { prefs.unregisterOnSharedPreferenceChangeListener(listener) }
    }
    return appearance
}

internal fun appearanceColorScheme(context: Context, appearance: Appearance, systemDark: Boolean): ColorScheme {
    val dark = appearance.mode.dark(systemDark)
    return when {
        appearance.dynamicColors && Build.VERSION.SDK_INT >= Build.VERSION_CODES.S ->
            if (dark) dynamicDarkColorScheme(context) else dynamicLightColorScheme(context)
        dark -> darkColorScheme(
            primary = Color(0xFFAEC5FF), onPrimary = Color(0xFF102451),
            primaryContainer = Color(0xFF233D77), onPrimaryContainer = Color(0xFFDCE6FF),
            background = Color(0xFF11131B), surface = Color(0xFF11131B),
            surfaceContainer = Color(0xFF1E2230),
        )
        else -> lightColorScheme(
            primary = Color(0xFF31569E), onPrimary = Color.White,
            primaryContainer = Color(0xFFDCE6FF), onPrimaryContainer = Color(0xFF102451),
            background = Color(0xFFF7F8FF), surface = Color(0xFFF7F8FF),
            surfaceContainer = Color(0xFFEAEDF8),
        )
    }
}

@OptIn(ExperimentalMaterial3ExpressiveApi::class)
@Composable
internal fun KizukuTheme(window: Window? = null, content: @Composable () -> Unit) {
    val context = LocalContext.current
    val appearance = rememberAppearance()
    val systemDark = isSystemInDarkTheme()
    val colors = appearanceColorScheme(context, appearance, systemDark)
    SideEffect {
        if (window != null) {
            val controller = WindowCompat.getInsetsController(window, window.decorView)
            controller.isAppearanceLightStatusBars = !appearance.mode.dark(systemDark)
            controller.isAppearanceLightNavigationBars = !appearance.mode.dark(systemDark)
        }
    }
    MaterialExpressiveTheme(
        colorScheme = colors,
        motionScheme = MotionScheme.expressive(),
        shapes = Shapes(medium = RoundedCornerShape(16.dp), large = RoundedCornerShape(24.dp)),
        content = content,
    )
}

@Composable
internal fun AppearanceSettings() {
    val context = LocalContext.current
    val appearance = rememberAppearance()
    Text("Appearance", style = MaterialTheme.typography.titleMedium)
    Column(Modifier.selectableGroup()) {
        ThemeMode.entries.forEach { mode ->
            Row(
                Modifier.fillMaxWidth().heightIn(min = 48.dp)
                    .selectable(appearance.mode == mode, onClick = { AppearancePreferences.setMode(context, mode) }, role = Role.RadioButton),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(12.dp),
            ) {
                RadioButton(selected = appearance.mode == mode, onClick = null)
                Text(mode.label)
            }
        }
    }
    HorizontalDivider()
    val supported = Build.VERSION.SDK_INT >= Build.VERSION_CODES.S
    Row(verticalAlignment = Alignment.CenterVertically) {
        Column(Modifier.weight(1f)) {
            Text("Wallpaper colors")
            Text(if (supported) "Use Material You colors from Android" else "Requires Android 12 or newer",
                style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
        }
        Switch(checked = supported && appearance.dynamicColors, enabled = supported,
            onCheckedChange = { AppearancePreferences.setDynamic(context, it) })
    }
}
