/*
 * Copyright (C) 2026 piko <https://github.com/crimera/piko>
 *
 * See the included NOTICE file for GPLv3 §7(b) terms that apply to this code.
 */

package app.morphe.extension.instagram.settings.preference.screens;

import static app.morphe.extension.instagram.utils.IgStr.str;

import android.content.Context;
import android.preference.PreferenceScreen;

import app.morphe.extension.instagram.constants.Constants;
import app.morphe.extension.instagram.patches.customise.appicon.AppIcons;
import app.morphe.extension.instagram.patches.customise.font.FontStorage;
import app.morphe.extension.instagram.settings.Settings;
import app.morphe.extension.instagram.settings.SettingsStatus;
import app.morphe.extension.instagram.settings.preference.PreferenceHelper;
import app.morphe.extension.instagram.settings.preference.widgets.AppIconPreference;
import app.morphe.extension.instagram.settings.preference.widgets.SeedColorPreference;
import app.morphe.extension.instagram.settings.preference.widgets.SwitchPref;
import app.morphe.extension.instagram.theme.MaterialYouTheme;

public final class AppearanceScreen {
    private AppearanceScreen() {}

    public static boolean isAvailable(Context context) {
        return SettingsStatus.changeLikeAnimation || SettingsStatus.removeEmptyBottomSpace || hasFontOptions()
                || MaterialYouTheme.isAmoledAvailable() || MaterialYouTheme.isMaterialYouAvailable()
                || canChangeAppIcon(context);
    }

    private static boolean canChangeAppIcon(Context context) {
        return SettingsStatus.changeAppIcon && AppIcons.isSupported(context);
    }

    private static boolean hasFontOptions() {
        return SettingsStatus.customFont || SettingsStatus.customEmojiFont;
    }

    public static void build(Context context, PreferenceScreen screen, PreferenceHelper helper) {
        if (canChangeAppIcon(context)) {
            screen.addPreference(new AppIconPreference(context));
        }
        if (MaterialYouTheme.isAmoledAvailable()) {
            screen.addPreference(helper.availableWhen(
                    helper.switchPreference(
                            str("awt_amoled_title"),
                            "",
                            Settings.AMOLED_THEME),
                    () -> MaterialYouTheme.canEnableAmoled(context)));
        }
        if (MaterialYouTheme.isMaterialYouAvailable()) {
            screen.addPreference(helper.switchPreference(
                    str("awt_material_you_title"), "", Settings.MATERIAL_YOU_THEME));
            screen.addPreference(helper.availableWhen(
                    new SeedColorPreference(context, str("awt_material_you_seed_title")),
                    MaterialYouTheme::isMaterialYouEnabled));
        }
        if (hasFontOptions()) {
            screen.addPreference(helper.buttonPreference(
                    str("awt_category_font"), "", Constants.AWT_FRAGMENT_FONT));
        }
        if (SettingsStatus.changeLikeAnimation) {
            screen.addPreference(helper.listPreference(
                    str("awt_change_like_animation"),
                    str("awt_change_like_animation_desc"),
                    Settings.CHANGE_LIKE_ANIMATION));
        }
        if (SettingsStatus.removeEmptyBottomSpace) {
            screen.addPreference(helper.switchPreference(
                    str("awt_remove_empty_bottom_space"), "", Settings.REMOVE_EMPTY_BOTTOM_SPACE));
        }
    }

    public static void buildFont(Context context, PreferenceScreen screen, PreferenceHelper helper) {
        if (SettingsStatus.customFont) {
            // Written here rather than left to the preference framework, which persists only after
            // this listener has run - FontStorage.useSystemFont() has to read the new value straight
            // away, from load() on the next start up.
            SwitchPref useSystemFont = new SwitchPref(context);
            useSystemFont.setTitle(str("awt_use_system_font"));
            useSystemFont.setSummary(str("awt_use_system_font_desc"));
            useSystemFont.setKey(Settings.USE_SYSTEM_FONT.key);
            useSystemFont.setPersistent(false);
            useSystemFont.setChecked(FontStorage.useSystemFont());
            useSystemFont.setOnPreferenceChangeListener((preference, newValue) -> {
                FontStorage.setUseSystemFont(Boolean.TRUE.equals(newValue));
                return true;
            });
            screen.addPreference(useSystemFont);

            screen.addPreference(helper.buttonPreference(
                    str("awt_pref_add_font"),
                    str("awt_pref_add_font_desc"),
                    "awt_pref_add_font"
            ));

            screen.addPreference(helper.buttonPreference(
                    str("awt_pref_delete_font"),
                    "",
                    "awt_pref_delete_font"
            ));
        }
        if (SettingsStatus.customEmojiFont) {
            screen.addPreference(helper.buttonPreference(
                    str("awt_pref_add_emoji"),
                    str("awt_pref_add_font_desc"),
                    "awt_pref_add_emoji"
            ));
            screen.addPreference(helper.buttonPreference(
                    str("awt_pref_delete_emoji"),
                    "",
                    "awt_pref_delete_emoji"
            ));
        }
    }
}
