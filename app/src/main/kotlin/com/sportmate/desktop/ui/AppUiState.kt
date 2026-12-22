package com.sportmate.desktop.ui

import com.sportmate.desktop.domain.model.ThemePreferenceEnum
import com.sportmate.desktop.ui.navigation.WorkspaceDestinationEnum

internal data class AppUiState(
    val themePreference: ThemePreferenceEnum = ThemePreferenceEnum.DARK,
    val destination: WorkspaceDestinationEnum = WorkspaceDestinationEnum.DASHBOARD,
) {
    fun isDarkTheme(systemDarkTheme: Boolean): Boolean = when (themePreference) {
        ThemePreferenceEnum.SYSTEM -> systemDarkTheme
        ThemePreferenceEnum.LIGHT -> false
        ThemePreferenceEnum.DARK -> true
    }
}
