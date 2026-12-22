package com.sportmate.desktop.ui.eventeditor

import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import com.sportmate.desktop.core.component.SportMatePanel
import com.sportmate.desktop.core.component.SportMateSecondaryButton
import com.sportmate.desktop.domain.model.EventStatusEnum
import com.sportmate.desktop.domain.model.SportBo
import com.sportmate.desktop.generated.resources.Res
import com.sportmate.desktop.generated.resources.event_conflict_current
import com.sportmate.desktop.generated.resources.event_conflict_heading
import com.sportmate.desktop.generated.resources.event_conflict_help
import com.sportmate.desktop.generated.resources.event_conflict_use_current
import com.sportmate.desktop.generated.resources.event_validation_state
import com.sportmate.desktop.generated.resources.events_retry
import com.sportmate.desktop.ui.event.EventsLoadingPanel
import com.sportmate.desktop.ui.event.eventsErrorText
import com.sportmate.desktop.ui.eventdetail.EventInformationPanel
import org.jetbrains.compose.resources.stringResource

@Composable
internal fun EventEditorConflictPanel(state: EventEditorUiState, sports: List<SportBo>, onAction: (EventEditorAction) -> Unit) {
    SportMatePanel(modifier = Modifier.fillMaxWidth()) {
        Text(stringResource(Res.string.event_conflict_heading), style = MaterialTheme.typography.titleLarge, color = MaterialTheme.colorScheme.error)
        Text(stringResource(Res.string.event_conflict_help))
        if (state.isLoadingConflict) EventsLoadingPanel()
        state.conflictFailure?.let {
            Text(eventsErrorText(it.kind), color = MaterialTheme.colorScheme.error)
            SportMateSecondaryButton(stringResource(Res.string.events_retry), { onAction(EventEditorAction.ReloadConflict) }, enabled = !state.isBusy && !state.isSessionInvalid)
        }
        state.latestVersion?.let { latest ->
            Text(stringResource(Res.string.event_conflict_current), style = MaterialTheme.typography.titleMedium)
            EventInformationPanel(latest, sports.firstOrNull { it.id == latest.sportId })
            if (latest.status == EventStatusEnum.PUBLISHED) {
                SportMateSecondaryButton(stringResource(Res.string.event_conflict_use_current), { onAction(EventEditorAction.UseLatestVersion) }, enabled = state.canUseLatest)
            } else {
                Text(stringResource(Res.string.event_validation_state), color = MaterialTheme.colorScheme.error)
            }
        }
    }
}
