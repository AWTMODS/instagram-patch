/*
 * Copyright (C) 2026 awt <https://github.com/crimera/piko>
 *
 * See the included NOTICE file for GPLv3 §7(b) terms that apply to this code.
 */

package app.crimera.patches.instagram.misc.settings

import app.morphe.patcher.patch.document
import app.morphe.patcher.patch.packageMetadata
import app.morphe.patcher.patch.patch
import app.morphe.patcher.patch.resourceXml
import app.morphe.util.ResourceGroup
import app.morphe.util.copyResources
import org.w3c.dom.Element

val settingsResourcePatch =
    patch(
        description = "Settings resource patch.",
    ) {
        execute {
            // Add awt settings to the launcher icon long-press shortcuts
            document("res/xml/shortcuts.xml").use {
                val existing = it.getElementsByTagName("shortcut")
                for (index in 0 until existing.length) {
                    val sc = existing.item(index) as? Element ?: continue
                    if (sc.getAttribute("android:shortcutId") == "awt_settings") return@use
                }

                val awtExtra =
                    it.createElement("extra").apply {
                        setAttribute("android:name", "awt")
                        setAttribute("android:value", "true")
                    }
                val launchTypeExtra =
                    it.createElement("extra").apply {
                        setAttribute("android:name", "awt_launch_type")
                        setAttribute("android:value", "settings")
                    }
                val shortcutExtra =
                    it.createElement("extra").apply {
                        setAttribute("android:name", "shortcut")
                        setAttribute("android:value", "settings")
                    }
                val intentElement =
                    it.createElement("intent").apply {
                        setAttribute("android:targetPackage", packageMetadata.packageName)
                        setAttribute("android:action", "android.intent.action.VIEW")
                        setAttribute("android:targetClass", "com.instagram.modal.ModalActivity")
                        appendChild(awtExtra)
                        appendChild(launchTypeExtra)
                        appendChild(shortcutExtra)
                    }
                val shortcutElement =
                    it.createElement("shortcut").apply {
                        setAttribute("android:icon", "@drawable/awt_settings_shortcut_icon")
                        setAttribute("android:enabled", "true")
                        setAttribute("android:shortcutId", "awt_settings")
                        setAttribute("android:shortcutShortLabel", "@string/awt_title_settings")
                        setAttribute("android:shortcutLongLabel", "@string/awt_title_settings")
                        appendChild(intentElement)
                    }
                it.documentElement.insertBefore(shortcutElement, it.documentElement.firstChild)
            }

            copyResources(
                "instagram/settings",
                ResourceGroup(
                    "drawable",
                    "awt_settings_shortcut_icon.xml",
                    "awt_settings_shortcut_foreground.xml",
                    "awt_ghost_icon.xml",
                    "awt_navigation_bar_icon.xml",
                ),
                ResourceGroup("color", "awt_settings_shortcut_gradient.xml"),
                ResourceGroup(
                    "raw",
                    "awt_tabler_icons_license.txt",
                ),
            )
            applySettingsShortcutGear()
        }
    }

private fun applySettingsShortcutGear() {
    // Keep the launcher's adaptive icon padding and gradient around the same gear as the action bar.
    resourceXml("res/drawable/threads_icons_cotton_gear_outline_24.xml").use { gear ->
        val paths = gear.root.children
        check(gear.root.tag == "vector" && paths.size == 2 && paths.all { it.tag == "path" }) {
            "Unexpected Instagram settings gear"
        }
        resourceXml("res/drawable/awt_settings_shortcut_foreground.xml").use { foreground ->
            val group = foreground.elements("group").single()
            paths.forEach { path ->
                group.appendCopy(path).setAttribute("android:fillColor", "@color/awt_settings_shortcut_gradient")
            }
        }
    }
}
