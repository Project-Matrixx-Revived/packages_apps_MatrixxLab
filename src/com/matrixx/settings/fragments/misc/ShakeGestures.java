/*
 * Copyright (C) 2023-2024 the risingOS Android Project
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 * http://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */
package com.matrixx.settings.fragments.misc;

import android.app.Activity;
import android.content.Context;
import android.content.ContentResolver;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.os.SystemProperties;
import android.util.Log;
import android.provider.Settings;

import androidx.preference.ListPreference;
import androidx.preference.Preference;

import com.android.internal.logging.nano.MetricsProto;
import com.android.settings.R;
import com.android.settings.SettingsPreferenceFragment;
import com.android.settings.search.BaseSearchIndexProvider;
import com.android.settingslib.search.SearchIndexable;

import java.util.List;

import lineageos.providers.LineageSettings;

import static org.lineageos.internal.util.DeviceKeysConstants.*;

@SearchIndexable
public class ShakeGestures extends SettingsPreferenceFragment {

    private static final String KEY_SHAKE_ACTION = "shake_gestures_action";

    private ListPreference mShakeAction;

    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        addPreferencesFromResource(R.xml.shake_settings_gestures);

        mShakeAction = findPreference(KEY_SHAKE_ACTION);
        if (mShakeAction != null) {
            mShakeAction.setOnPreferenceChangeListener((pref, newValue) -> {
                if (LaunchAppAction.isLaunchApp(newValue)) {
                    // The picker sets the action once an app is picked.
                    LaunchAppAction.openPicker(getContext(),
                            LineageSettings.System.KEY_SHAKE_GESTURE_ACTION, pref.getTitle(),
                            getMetricsCategory());
                    return false;
                }
                return true;
            });
        }
    }

    @Override
    public void onResume() {
        super.onResume();
        refreshActionList(mShakeAction, LineageSettings.System.KEY_SHAKE_GESTURE_ACTION);
    }

    /** Reloads an action list, e.g. after an app was picked for "Open app". */
    private void refreshActionList(ListPreference pref, String setting) {
        if (pref == null) return;
        final Action current = Action.fromIntSafe(parseAction(pref.getValue()));
        final Action action = Action.fromSettings(getContentResolver(), setting, current);
        pref.setValue(Integer.toString(action.ordinal()));
        pref.setSummary(LaunchAppAction.isLaunchApp(pref.getValue())
                ? LaunchAppAction.getSummary(getContext(), setting) : pref.getEntry());
    }

    private static int parseAction(String value) {
        try {
            return value == null ? 0 : Integer.parseInt(value);
        } catch (NumberFormatException e) {
            return 0;
        }
    }

    @Override
    public int getMetricsCategory() {
        return MetricsProto.MetricsEvent.VIEW_UNKNOWN;
    }

    /**
     * For search
     */
    public static final BaseSearchIndexProvider SEARCH_INDEX_DATA_PROVIDER =
            new BaseSearchIndexProvider(R.xml.shake_settings_gestures) {
                @Override
                public List<String> getNonIndexableKeys(Context context) {
                    List<String> keys = super.getNonIndexableKeys(context);
                    return keys;
                }
            };
}
