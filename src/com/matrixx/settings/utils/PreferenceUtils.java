/*
 * SPDX-FileCopyrightText: Evolution X
 * SPDX-FileCopyrightText: Project Matrixx
 * SPDX-License-Identifier: Apache-2.0
 */

package com.matrixx.settings.utils;

import androidx.preference.Preference;
import androidx.preference.PreferenceGroup;

import com.matrixx.settings.preferences.GlobalSettingPrimarySwitchPreference;
import com.matrixx.settings.preferences.SecureSettingPrimarySwitchPreference;
import com.matrixx.settings.preferences.SystemSettingPrimarySwitchPreference;

import java.util.ArrayList;
import java.util.List;

public class PreferenceUtils {

    public static void reloadCustomPrimarySwitches(PreferenceGroup group) {
        if (group == null) return;
        reloadCustomPrimarySwitches(getAllPreferences(group));
    }

    public static void reloadCustomPrimarySwitches(List<Preference> prefs) {
        for (Preference p : prefs) {
            if (p instanceof SecureSettingPrimarySwitchPreference) {
                ((SecureSettingPrimarySwitchPreference) p).loadValue();
            } else if (p instanceof SystemSettingPrimarySwitchPreference) {
                ((SystemSettingPrimarySwitchPreference) p).loadValue();
            } else if (p instanceof GlobalSettingPrimarySwitchPreference) {
                ((GlobalSettingPrimarySwitchPreference) p).loadValue();
            }
        }
    }

    public static List<Preference> getAllPreferences(PreferenceGroup group) {
        List<Preference> preferences = new ArrayList<>();
        for (int i = 0; i < group.getPreferenceCount(); i++) {
            Preference pref = group.getPreference(i);
            preferences.add(pref);
            if (pref instanceof PreferenceGroup) {
                preferences.addAll(getAllPreferences((PreferenceGroup) pref));
            }
        }
        return preferences;
    }
}
