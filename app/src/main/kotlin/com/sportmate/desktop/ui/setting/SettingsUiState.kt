package com.sportmate.desktop.ui.setting

import com.sportmate.desktop.domain.model.ThemePreferenceEnum

internal data class SettingsUiState(
    val themePreference: ThemePreferenceEnum = ThemePreferenceEnum.DARK,
    val isSaving: Boolean = false,
    val saveFailed: Boolean = false,
)
