package com.sportmate.desktop.ui.dashboard

import androidx.compose.runtime.Composable
import com.sportmate.desktop.core.component.SportMateBrandBanner
import com.sportmate.desktop.domain.model.EventBo
import com.sportmate.desktop.domain.model.SportBo
import com.sportmate.desktop.generated.resources.Res
import com.sportmate.desktop.generated.resources.dashboard_description
import com.sportmate.desktop.generated.resources.dashboard_title
import com.sportmate.desktop.ui.navigation.WorkspaceDestinationEnum
import org.jetbrains.compose.resources.stringResource

@Composable
internal fun DashboardContent(
    state: DashboardUiState,
    sports: List<SportBo>,
    onRefresh: () -> Unit,
    onNavigate: (WorkspaceDestinationEnum) -> Unit,
    onOpenEvent: (EventBo) -> Unit,
) {
    SportMateBrandBanner(
        stringResource(Res.string.dashboard_title),
        stringResource(Res.string.dashboard_description),
    )
    DashboardTerritoryPanel(state.context)
    DashboardActionsPanel(onNavigate)
    DashboardUpcomingPanel(state, sports, onRefresh, onOpenEvent)
}
