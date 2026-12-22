package com.sportmate.desktop.ui.dashboard

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.runtime.Composable
import com.sportmate.desktop.core.theme.SportMateDimension
import com.sportmate.desktop.ui.navigation.WorkspaceDestinationEnum

@Composable
internal fun DashboardScreen(onNavigate: (WorkspaceDestinationEnum) -> Unit) {
    Column(verticalArrangement = Arrangement.spacedBy(SportMateDimension.spacingMedium)) {
        DashboardContent(onNavigate)
    }
}
