/*
 * Copyright (C) 2026 piko <https://github.com/crimera/piko>
 *
 * See the included NOTICE file for GPLv3 §7(b) terms that apply to this code.
 */

package app.morphe.extension.instagram.settings.preference.screens;

import static app.morphe.extension.instagram.utils.IgStr.str;

import android.preference.PreferenceScreen;

import app.morphe.extension.crimera.sharedPreference.SharedPref;
import app.morphe.extension.instagram.settings.Settings;
import app.morphe.extension.instagram.settings.SettingsStatus;
import app.morphe.extension.instagram.settings.preference.PreferenceHelper;

public final class DmScreen {
    private DmScreen() {}

    public static boolean isAvailable() {
        return SettingsStatus.markChatAsRead || SettingsStatus.unlimitedReplaysOnEphemeralMedia
                || SettingsStatus.saveDeletedMessages || SettingsStatus.inboxLock || SettingsStatus.hiddenChats
                || SettingsStatus.disableDisappearingMessagesGesture || SettingsStatus.sendKeyboardGifs;
    }

    public static void build(PreferenceScreen screen, PreferenceHelper helper) {
        if (!isAvailable()) return;

        if (SettingsStatus.disableDisappearingMessagesGesture) {
            screen.addPreference(helper.switchPreference(
                    str("awt_disable_disappearing_messages_gesture"),
                    str("awt_disable_disappearing_messages_gesture_desc"),
                    Settings.DISABLE_DISAPPEARING_MESSAGES_GESTURE));
        }

        if (SettingsStatus.sendKeyboardGifs) {
            screen.addPreference(helper.switchPreference(
                    str("awt_send_keyboard_gifs"),
                    str("awt_send_keyboard_gifs_desc"),
                    Settings.SEND_KEYBOARD_GIFS));
        }

        if (SettingsStatus.unlimitedReplaysOnEphemeralMedia) {
            screen.addPreference(helper.switchPreference(
                    str("awt_unlimited_replays"),
                    str("awt_unlimited_replays_desc"),
                    Settings.UNLIMITED_REPLAYS));
            screen.addPreference(helper.switchPreference(
                    str("awt_ephemeral_caption"),
                    str("awt_ephemeral_caption_desc"),
                    Settings.EPHEMERAL_MEDIA_CAPTION));
        }

        if (SettingsStatus.markChatAsRead) {
            screen.addPreference(helper.switchPreference(
                    str("awt_enable_mark_chat_as_read"),
                    str("awt_enable_mark_chat_as_read_desc"),
                    Settings.ENABLE_MARK_CHAT_AS_READ));
        }

        if (SettingsStatus.inboxLock) {
            screen.addPreference(helper.switchPreference(
                    str("awt_inbox_lock"), str("awt_inbox_lock_desc"), Settings.INBOX_LOCK));
            screen.addPreference(helper.availableWhen(
                    helper.switchPreference(
                            str("awt_inbox_lock_notifications"),
                            str("awt_inbox_lock_notifications_desc"),
                            Settings.INBOX_LOCK_NOTIFICATIONS),
                    () -> SharedPref.getBooleanPref(Settings.INBOX_LOCK)));
        }

        if (SettingsStatus.hiddenChats) {
            screen.addPreference(helper.switchPreference(
                    str("awt_hidden_chats"), str("awt_hidden_chats_desc"), Settings.HIDDEN_CHATS));
            screen.addPreference(helper.availableWhen(
                    helper.buttonPreference(
                            str("awt_view_hidden_chats"),
                            "",
                            "view_hidden_chats"),
                    () -> SharedPref.getBooleanPref(Settings.HIDDEN_CHATS)));
            screen.addPreference(helper.availableWhen(
                    helper.switchPreference(
                            str("awt_hidden_chats_mute"),
                            str("awt_hidden_chats_mute_desc"),
                            Settings.HIDDEN_CHATS_MUTE),
                    () -> SharedPref.getBooleanPref(Settings.HIDDEN_CHATS)));
        }

        if (SettingsStatus.saveDeletedMessages) {
            screen.addPreference(helper.switchPreference(
                    str("awt_save_deleted_messages"),
                    str("awt_save_deleted_messages_desc"),
                    Settings.SAVE_DELETED_MESSAGES));
            screen.addPreference(helper.buttonPreference(
                    str("awt_view_deleted_messages"), "", "view_deleted_messages"));
        }
    }
}
