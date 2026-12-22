package com.sportmate.desktop.ui

import com.sportmate.desktop.domain.model.ThemePreferenceEnum
import com.sportmate.desktop.ui.navigation.WorkspaceDestinationEnum

internal data class AppUiState(
    val themePreference: ThemePreferenceEnum = ThemePreferenceEnum.DARK,
    val destination: WorkspaceDestinationEnum = WorkspaceDestinationEnum.DASHBOARD,
) {
    val isDarkTheme: Boolean get() = themePreference == ThemePreferenceEnum.DARK
}
