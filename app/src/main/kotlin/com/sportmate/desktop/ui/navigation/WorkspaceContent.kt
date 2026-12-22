package com.sportmate.desktop.ui.navigation

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import com.sportmate.desktop.core.theme.SportMateDimension
import com.sportmate.desktop.domain.model.ThemePreferenceEnum
import com.sportmate.desktop.ui.dashboard.DashboardScreen
import com.sportmate.desktop.ui.setting.SettingsScreen

@Composable
internal fun WorkspaceContent(
    destination: WorkspaceDestinationEnum,
    onNavigate: (WorkspaceDestinationEnum) -> Unit,
    darkTheme: Boolean,
    onThemePreferenceChange: (ThemePreferenceEnum) -> Unit,
    context: com.sportmate.desktop.domain.model.MunicipalContextBo,
    modifier: Modifier = Modifier,
) {
    Column(modifier = modifier.fillMaxSize()) {
        WorkspaceHeader(destination, context)
        Column(
            modifier = Modifier.weight(SportMateDimension.EQUAL_PANEL_WEIGHT).verticalScroll(rememberScrollState()).padding(SportMateDimension.spacingLarge),
            verticalArrangement = Arrangement.spacedBy(SportMateDimension.spacingMedium),
        ) {
            when (destination) {
                WorkspaceDestinationEnum.DASHBOARD -> DashboardScreen(onNavigate)
                WorkspaceDestinationEnum.SETTINGS -> SettingsScreen(darkTheme, onThemePreferenceChange)
                else -> WorkspacePendingContent(destination)
            }
        }
    }
}
