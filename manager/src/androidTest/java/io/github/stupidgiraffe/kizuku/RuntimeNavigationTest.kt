package io.github.stupidgiraffe.kizuku

import android.content.Intent
import android.graphics.Bitmap
import android.graphics.drawable.AdaptiveIconDrawable
import android.os.ParcelFileDescriptor
import android.os.SystemClock
import android.view.accessibility.AccessibilityNodeInfo
import androidx.test.ext.junit.runners.AndroidJUnit4
import androidx.test.platform.app.InstrumentationRegistry
import org.junit.Test
import org.junit.runner.RunWith
import java.io.File
import java.util.UUID
import java.util.zip.ZipEntry
import java.util.zip.ZipOutputStream

/** Exercise actual Compose navigation on a connected host with a local, script-free fixture. */
@RunWith(AndroidJUnit4::class)
class RuntimeNavigationTest {
    private val instrumentation = InstrumentationRegistry.getInstrumentation()
    private val app = instrumentation.targetContext

    @Test fun homeToModulesAndConsent() {
        val host = awaitRuntimeTestHost()
        val icon = app.packageManager.getApplicationIcon(app.packageName) as AdaptiveIconDrawable
        check(icon.background != null && icon.foreground != null)
        val id = "navigation_" + UUID.randomUUID().toString().replace("-", "")
        val archive = File.createTempFile("navigation", ".zip", app.cacheDir)
        var installed = false
        try {
            ZipOutputStream(archive.outputStream()).use { zip ->
                zip.putNextEntry(ZipEntry("module.prop"))
                zip.write(("id=$id\nname=Local dashboard\nversion=1.0\nversionCode=1\n" +
                    "description=Device status and diagnostics\naxeronPlugin=30000\n").toByteArray())
                zip.closeEntry()
                zip.putNextEntry(ZipEntry("webroot/index.html"))
                zip.write("<title>Local dashboard</title>".toByteArray())
                zip.closeEntry()
            }
            ParcelFileDescriptor.open(archive, ParcelFileDescriptor.MODE_READ_ONLY).use {
                check(host.installRuntimePlugin(it).getString("id") == id)
                installed = true
            }
            val activity = instrumentation.startActivitySync(
                Intent(app, MainActivity::class.java).addFlags(Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TASK)
            )
            try {
                await("Modules")
                capture("home")
                tap("Modules")
                await("Local dashboard")
                capture("modules")
                tap("Disabled")
                await("No matching modules.")
                tap("Clear filters")
                await("Local dashboard")
                tap("WebUI")
                await("Open read-only")
                await("Allow this session")
                capture("consent")
            } finally {
                instrumentation.runOnMainSync { activity.finish() }
            }
        } finally {
            archive.delete()
            if (installed) host.controlRuntimePlugin(id, "remove")
        }
    }

    private fun capture(name: String) {
        instrumentation.waitForIdleSync()
        val image = checkNotNull(instrumentation.uiAutomation.takeScreenshot())
        try {
            File(app.getExternalFilesDir(null), "runtime-$name.png").outputStream().use {
                check(image.compress(Bitmap.CompressFormat.PNG, 100, it))
            }
        } finally { image.recycle() }
    }

    private fun tap(label: String) {
        var node = await(label)
        while (!node.isClickable) node = checkNotNull(node.parent)
        check(node.performAction(AccessibilityNodeInfo.ACTION_CLICK)) { "Failed to click $label" }
    }

    private fun await(label: String): AccessibilityNodeInfo {
        fun search(node: AccessibilityNodeInfo): AccessibilityNodeInfo? {
            if (node.text?.toString() == label) return node
            for (i in 0 until node.childCount) node.getChild(i)?.let { child -> search(child)?.let { return it } }
            return null
        }
        val deadline = SystemClock.elapsedRealtime() + 12_000
        while (SystemClock.elapsedRealtime() < deadline) {
            instrumentation.uiAutomation.rootInActiveWindow?.let(::search)?.let { return it }
            SystemClock.sleep(100)
        }
        error("Runtime navigation did not show $label")
    }
}
