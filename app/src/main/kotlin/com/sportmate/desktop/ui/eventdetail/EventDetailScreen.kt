package com.sportmate.desktop.ui.eventdetail

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import com.sportmate.desktop.core.component.SportMatePanel
import com.sportmate.desktop.core.theme.SportMateDimension
import com.sportmate.desktop.domain.model.EventBo
import com.sportmate.desktop.domain.model.NetworkFailureEnum
import com.sportmate.desktop.domain.model.SportBo
import com.sportmate.desktop.generated.resources.Res
import com.sportmate.desktop.generated.resources.event_participant_empty
import com.sportmate.desktop.generated.resources.event_participant_heading
import com.sportmate.desktop.generated.resources.event_participant_total
import com.sportmate.desktop.ui.event.EventsErrorPanel
import com.sportmate.desktop.ui.event.EventsLoadingPanel
import org.jetbrains.compose.resources.stringResource

@Composable
internal fun EventDetailScreen(
    state: EventDetailUiState,
    sports: List<SportBo>,
    onAction: (EventDetailAction) -> Unit,
    onEdit: (EventBo) -> Unit,
    onBack: () -> Unit,
    modifier: Modifier = Modifier,
) {
    if (state.isCancelDialogOpen) EventCancellationDialog(state, onAction)
    if (state.expulsionTarget != null) ParticipantExpulsionDialog(state, onAction)
    Column(modifier = modifier.fillMaxSize()) {
        LazyColumn(
            modifier = Modifier.weight(SportMateDimension.EQUAL_PANEL_WEIGHT).fillMaxWidth(),
            contentPadding = PaddingValues(SportMateDimension.spacingLarge),
            verticalArrangement = Arrangement.spacedBy(SportMateDimension.spacingMedium),
        ) {
            item { EventDetailActions(state, onBack, onEdit, onAction) }
            if (state.isSessionInvalid) {
                item { EventsErrorPanel(NetworkFailureEnum.UNAUTHENTICATED) {} }
            } else {
                item { EventDetailNotice(state) }
                when {
                    state.isLoading || state.isMutating -> item { EventsLoadingPanel() }
                    state.failure != null -> item { EventsErrorPanel(state.failure.kind) { onAction(EventDetailAction.Refresh) } }
                    state.event != null -> {
                        val event = state.event
                        item { EventInformationPanel(event, sports.firstOrNull { it.id == event.sportId }) }
                        item {
                            Text(stringResource(Res.string.event_participant_heading), style = MaterialTheme.typography.titleLarge)
                        }
                        when {
                            state.isParticipantsLoading -> item { EventsLoadingPanel() }
                            state.participantsFailure != null -> item { EventsErrorPanel(state.participantsFailure.kind) { onAction(EventDetailAction.RetryParticipants) } }
                            state.participants != null -> {
                                item { Text(stringResource(Res.string.event_participant_total, state.participants.totalElements.toString())) }
                                if (state.participants.items.isEmpty()) item {
                                    SportMatePanel(modifier = Modifier.fillMaxWidth()) { Text(stringResource(Res.string.event_participant_empty)) }
                                } else items(state.participants.items, key = { it.registrationId }) { ParticipantRow(it, state.canExpel(it)) { onAction(EventDetailAction.RequestExpulsion(it.registrationId)) } }
                            }
                        }
                    }
                }
            }
        }
        if (!state.isSessionInvalid) ParticipantPagination(state, onAction)
    }
}
