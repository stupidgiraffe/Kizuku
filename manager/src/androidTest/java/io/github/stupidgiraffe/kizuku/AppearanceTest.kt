package io.github.stupidgiraffe.kizuku

import androidx.compose.ui.graphics.Color
import androidx.test.ext.junit.runners.AndroidJUnit4
import androidx.test.platform.app.InstrumentationRegistry
import org.junit.Assert.*
import org.junit.Test
import org.junit.runner.RunWith

@RunWith(AndroidJUnit4::class)
class AppearanceTest {
    @Test fun persistedModesAndColorSelection() {
        val app = InstrumentationRegistry.getInstrumentation().targetContext
        val original = AppearancePreferences.read(app)
        try {
            for (mode in ThemeMode.entries) {
                AppearancePreferences.setMode(app, mode)
                AppearancePreferences.setDynamic(app, false)
                assertEquals(Appearance(mode, false), AppearancePreferences.read(app))
                for (systemDark in listOf(false, true)) {
                    val expectedDark = mode == ThemeMode.DARK || mode == ThemeMode.SYSTEM && systemDark
                    assertEquals(expectedDark, mode.dark(systemDark))
                    val expected = if (expectedDark) Color(0xFF11131B) else Color(0xFFF7F8FF)
                    assertEquals(expected, appearanceColorScheme(app, AppearancePreferences.read(app), systemDark).background)
                }
            }
            AppearancePreferences.setDynamic(app, true)
            assertTrue(AppearancePreferences.read(app).dynamicColors)
            appearanceColorScheme(app, AppearancePreferences.read(app), false)
            appearanceColorScheme(app, AppearancePreferences.read(app), true)
        } finally {
            AppearancePreferences.setMode(app, original.mode)
            AppearancePreferences.setDynamic(app, original.dynamicColors)
        }
    }
}
