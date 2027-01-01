package app.lowmist.extension.telegramx.settings;

import android.app.AlertDialog;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.preference.Preference;
import android.preference.PreferenceCategory;
import android.preference.PreferenceFragment;
import android.preference.PreferenceScreen;
import android.preference.SwitchPreference;

import androidx.annotation.Nullable;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

import app.lowmist.extension.telegramx.names.CustomNamesActivity;
import app.morphe.extension.shared.Logger;
import app.morphe.extension.shared.ResourceUtils;
import app.morphe.extension.shared.Utils;
import app.morphe.extension.shared.settings.BooleanSetting;
import app.morphe.extension.shared.settings.Setting;

/**
 * Lists the settings of the patches that are applied.
 */
@SuppressWarnings("deprecation") // The newer version of this class is not part of Android.
public final class LowMistSettingsFragment extends PreferenceFragment {

    /**
     * Category with its settings, in the order they are shown.
     */
    private static Map<String, Setting<?>[]> getCategories() {
        Map<String, Setting<?>[]> categories = new LinkedHashMap<>();
        categories.put("lowmist_category_chats", new Setting<?>[]{
                Settings.CUSTOM_NAMES,
                Settings.HIDE_PINNED_MESSAGES,
                Settings.HIDE_BIRTHDAY_SUGGESTION,
                Settings.HIDE_SPONSORED_MESSAGES,
                Settings.HIDE_PROXY_SPONSOR,
                Settings.KEEP_DELETED_MESSAGES,
                Settings.REVEAL_SPOILERS
        });
        categories.put("lowmist_category_saving", new Setting<?>[]{
                Settings.UNLOCK_RESTRICTED_CONTENT,
                Settings.RELIABLE_FILE_SAVING
        });
        categories.put("lowmist_category_privacy", new Setting<?>[]{
                Settings.HIDE_READ_RECEIPTS,
                Settings.HIDE_TYPING,
                Settings.STAY_OFFLINE
        });
        categories.put("lowmist_category_appearance", new Setting<?>[]{
                Settings.MONET_THEME,
                Settings.MONET_BLACK_BACKGROUND
        });
        categories.put("lowmist_category_app", new Setting<?>[]{
                Settings.DISABLE_UPDATE_CHECKS
        });
        return categories;
    }

    @Override
    public void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        try {
            Context context = getActivity();
            PreferenceScreen screen = getPreferenceManager().createPreferenceScreen(context);
            List<String> includedSettings = SettingsPatch.getIncludedSettings();

            for (Map.Entry<String, Setting<?>[]> entry : getCategories().entrySet()) {
                PreferenceCategory category = new PreferenceCategory(context);
                category.setTitle(ResourceUtils.getString(entry.getKey()));
                // Must be part of the screen before settings are added to it.
                screen.addPreference(category);

                for (Setting<?> setting : entry.getValue()) {
                    if (includedSettings.contains(setting.key)) {
                        category.addPreference(createPreference(context, setting));
                    }
                }

                if (category.getPreferenceCount() == 0) screen.removePreference(category);
            }

            Utils.setPreferenceTitlesToMultiLine(screen);
            setPreferenceScreen(screen);
            updateAvailability();
        } catch (Exception ex) {
            Logger.printException(() -> "onCreate failure", ex);
        }
    }

    private Preference createPreference(Context context, Setting<?> setting) {
        Preference preference = setting instanceof BooleanSetting booleanSetting
                ? createSwitch(context, booleanSetting)
                : new Preference(context);
        preference.setKey(setting.key);
        // The setting saves itself.
        preference.setPersistent(false);
        preference.setTitle(ResourceUtils.getString(setting.key + "_title"));
        preference.setSummary(ResourceUtils.getString(setting.key + "_summary"));

        if (setting == Settings.CUSTOM_NAMES) {
            preference.setIntent(new Intent(context, CustomNamesActivity.class));
        }
        return preference;
    }

    private SwitchPreference createSwitch(Context context, BooleanSetting setting) {
        SwitchPreference preference = new SwitchPreference(context);
        preference.setChecked(setting.get());
        preference.setOnPreferenceChangeListener((changed, value) -> {
            setting.save((Boolean) value);
            updateAvailability();
            if (setting.rebootApp) showRestartDialog();
            return true;
        });
        return preference;
    }

    /**
     * Disables settings that do nothing because another setting is off.
     */
    private void updateAvailability() {
        for (Setting<?>[] settings : getCategories().values()) {
            for (Setting<?> setting : settings) {
                Preference preference = findPreference(setting.key);
                if (preference != null) preference.setEnabled(setting.isAvailable());
            }
        }
    }

    private void showRestartDialog() {
        new AlertDialog.Builder(getActivity())
                .setMessage(ResourceUtils.getString("lowmist_restart_message"))
                .setNegativeButton(ResourceUtils.getString("lowmist_restart_later"), null)
                .setPositiveButton(
                        ResourceUtils.getString("lowmist_restart_now"),
                        (dialog, button) -> Utils.restartApp(getActivity())
                )
                .show();
    }
}
