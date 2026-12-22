package com.sportmate.desktop.ui.setting

import androidx.compose.runtime.Composable
import com.sportmate.desktop.domain.model.ThemePreferenceEnum

@Composable
internal fun SettingsScreen(state: SettingsUiState, onThemePreferenceChange: (ThemePreferenceEnum) -> Unit) {
    SettingsAppearancePanel(state, onThemePreferenceChange)
    SettingsAboutPanel(state.themePreference == ThemePreferenceEnum.DARK)
}
