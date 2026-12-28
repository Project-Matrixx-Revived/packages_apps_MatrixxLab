/*
 * SPDX-FileCopyrightText: Evolution X
 * SPDX-FileCopyrightText: Project Matrixx
 * SPDX-License-Identifier: Apache-2.0
 */

package com.matrixx.settings.fragments.misc

import androidx.compose.foundation.layout.size
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Check
import androidx.compose.material.icons.rounded.Close
import androidx.compose.material3.Icon
import androidx.compose.material3.Switch
import androidx.compose.material3.SwitchDefaults
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import com.android.settingslib.spa.framework.theme.isSpaExpressiveEnabled

// Moved out of Evolver's SpoofingSharedUi so the shared Expressive rows can use it.
@Composable
fun CheckCloseSwitch(
    checked: Boolean,
    onCheckedChange: (Boolean) -> Unit,
    modifier: Modifier = Modifier,
    enabled: Boolean = true,
) {
    Switch(
        checked = checked,
        onCheckedChange = onCheckedChange,
        modifier = modifier.switchFocusRing(),
        enabled = enabled,
        thumbContent = if (isSpaExpressiveEnabled) {
            {
                Icon(
                    imageVector = if (checked) Icons.Rounded.Check else Icons.Rounded.Close,
                    contentDescription = null,
                    modifier = Modifier.size(SwitchDefaults.IconSize),
                )
            }
        } else {
            null
        },
    )
}
