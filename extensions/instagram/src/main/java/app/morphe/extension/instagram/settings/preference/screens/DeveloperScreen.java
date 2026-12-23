/*
 * Copyright (C) 2026 piko <https://github.com/crimera/piko>
 *
 * See the included NOTICE file for GPLv3 §7(b) terms that apply to this code.
 */

package app.morphe.extension.instagram.settings.preference.screens;

import static app.morphe.extension.instagram.utils.IgStr.str;

import android.preference.PreferenceScreen;

import app.morphe.extension.crimera.sharedPreference.SharedPref;
import app.morphe.extension.instagram.constants.Constants;
import app.morphe.extension.instagram.settings.Settings;
import app.morphe.extension.instagram.settings.SettingsStatus;
import app.morphe.extension.instagram.settings.preference.PreferenceHelper;
import app.morphe.extension.instagram.utils.Pref;

public final class DeveloperScreen {
    private DeveloperScreen() {}

    public static boolean isAvailable() {
        return SettingsStatus.enableDeveloperOptions || SettingsStatus.recommendedFlags;
    }

    public static void build(PreferenceScreen screen, PreferenceHelper helper) {
        if (!isAvailable()) return;

        if (SettingsStatus.recommendedFlags) {
            screen.addPreference(helper.buttonPreference(
                    str("awt_category_rec_flags"),
                    str("awt_category_rec_flags_desc"),
                    Constants.AWT_FRAGMENT_REC_FLAGS));
        }

        if (SettingsStatus.enableDeveloperOptions) {
            screen.addPreference(helper.switchPreference(
                    str("awt_enable_dev_options"),
                    str("awt_enable_dev_options_desc"),
                    Settings.DEVELOPER_OPTIONS));
            screen.addPreference(helper.availableWhen(
                    helper.switchPreference(
                            str("awt_directly_open_metaconfig"),
                            str("awt_directly_open_metaconfig_desc"),
                            Settings.DIRECTLY_OPEN_METACONFIG),
                    () -> SharedPref.getBooleanPref(Settings.DEVELOPER_OPTIONS)));
            screen.addPreference(helper.buttonPreference(
                    str("awt_export_dev_overrides"), "", "awt_export_dev_overrides"));
            screen.addPreference(helper.buttonPreference(
                    str("awt_import_dev_overrides"), "", "awt_import_dev_overrides"));
            screen.addPreference(helper.buttonPreference(
                    str("awt_import_id_mapping"), "", "awt_import_id_mapping"));
            screen.addPreference(helper.buttonPreference(
                    str("awt_download_id_mapping"), "", "awt_download_id_mapping"));

            if (Pref.awtDebug()) {
                screen.addPreference(helper.buttonPreference(
                        str("awt_export_experiment_list"), "", "awt_export_experiment_list"));

                screen.addPreference(helper.buttonPreference(
                        str("awt_export_experiment_mappings"), "", "awt_export_experiment_mappings"));
            }
        }
    }
}
