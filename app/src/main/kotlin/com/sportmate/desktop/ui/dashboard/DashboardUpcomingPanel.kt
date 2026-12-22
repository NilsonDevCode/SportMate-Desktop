package com.sportmate.desktop.ui.dashboard

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import com.sportmate.desktop.core.component.SportMatePanel
import com.sportmate.desktop.core.component.SportMateSecondaryButton
import com.sportmate.desktop.core.theme.SportMateDimension
import com.sportmate.desktop.domain.model.EventBo
import com.sportmate.desktop.domain.model.SportBo
import com.sportmate.desktop.generated.resources.Res
import com.sportmate.desktop.generated.resources.dashboard_refresh
import com.sportmate.desktop.generated.resources.dashboard_upcoming
import com.sportmate.desktop.generated.resources.dashboard_upcoming_empty
import com.sportmate.desktop.ui.event.EventCard
import com.sportmate.desktop.ui.event.EventsErrorPanel
import com.sportmate.desktop.ui.event.EventsLoadingPanel
import org.jetbrains.compose.resources.stringResource

@Composable
internal fun DashboardUpcomingPanel(
    state: DashboardUiState,
    sports: List<SportBo>,
    onRefresh: () -> Unit,
    onOpenEvent: (EventBo) -> Unit,
) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically,
    ) {
        Text(stringResource(Res.string.dashboard_upcoming), style = MaterialTheme.typography.titleLarge)
        SportMateSecondaryButton(
            stringResource(Res.string.dashboard_refresh), onRefresh,
            enabled = !state.isLoading && !state.isSessionInvalid,
        )
    }
    when {
        state.isLoading -> EventsLoadingPanel()
        state.failure != null -> EventsErrorPanel(state.failure.kind, onRefresh)
        state.upcoming.isEmpty() -> SportMatePanel(modifier = Modifier.fillMaxWidth()) {
            Text(stringResource(Res.string.dashboard_upcoming_empty))
        }
        else -> state.upcoming.forEach { event ->
            EventCard(event, sports.firstOrNull { it.id == event.sportId }, { onOpenEvent(event) })
        }
    }
}
