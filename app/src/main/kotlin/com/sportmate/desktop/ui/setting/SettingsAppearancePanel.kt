package com.sportmate.desktop.ui.setting

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import com.sportmate.desktop.core.component.SportMatePanel
import com.sportmate.desktop.core.theme.SportMateDimension
import com.sportmate.desktop.domain.model.ThemePreferenceEnum
import com.sportmate.desktop.generated.resources.Res
import com.sportmate.desktop.generated.resources.settings_appearance
import com.sportmate.desktop.generated.resources.settings_appearance_description
import com.sportmate.desktop.generated.resources.settings_dark
import com.sportmate.desktop.generated.resources.settings_light
import com.sportmate.desktop.generated.resources.settings_save_failed
import org.jetbrains.compose.resources.stringResource

@Composable
internal fun SettingsAppearancePanel(state: SettingsUiState, onSelect: (ThemePreferenceEnum) -> Unit) {
    SportMatePanel(Modifier.fillMaxWidth()) {
        Text(stringResource(Res.string.settings_appearance), style = MaterialTheme.typography.titleLarge)
        Text(stringResource(Res.string.settings_appearance_description), style = MaterialTheme.typography.bodyMedium)
        Row(horizontalArrangement = Arrangement.spacedBy(SportMateDimension.spacingMedium)) {
            SettingsThemeOption(stringResource(Res.string.settings_light), state.themePreference == ThemePreferenceEnum.LIGHT, !state.isSaving) { onSelect(ThemePreferenceEnum.LIGHT) }
            SettingsThemeOption(stringResource(Res.string.settings_dark), state.themePreference == ThemePreferenceEnum.DARK, !state.isSaving) { onSelect(ThemePreferenceEnum.DARK) }
        }
        if (state.saveFailed) Text(stringResource(Res.string.settings_save_failed), color = MaterialTheme.colorScheme.error)
    }
}
