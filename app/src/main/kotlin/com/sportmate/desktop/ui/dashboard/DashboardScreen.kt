package com.sportmate.desktop.ui.dashboard

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.runtime.Composable
import com.sportmate.desktop.core.theme.SportMateDimension
import com.sportmate.desktop.domain.model.EventBo
import com.sportmate.desktop.domain.model.SportBo
import com.sportmate.desktop.ui.navigation.WorkspaceDestinationEnum

@Composable
internal fun DashboardScreen(
    state: DashboardUiState,
    sports: List<SportBo>,
    onRefresh: () -> Unit,
    onNavigate: (WorkspaceDestinationEnum) -> Unit,
    onOpenEvent: (EventBo) -> Unit,
) {
    Column(verticalArrangement = Arrangement.spacedBy(SportMateDimension.spacingMedium)) {
        DashboardContent(state, sports, onRefresh, onNavigate, onOpenEvent)
    }
}
