package com.sportmate.desktop.ui.eventeditor

import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import com.sportmate.desktop.core.component.SportMatePanel
import com.sportmate.desktop.core.component.SportMateSecondaryButton
import com.sportmate.desktop.domain.model.NetworkResult
import com.sportmate.desktop.domain.model.SportBo
import com.sportmate.desktop.generated.resources.Res
import com.sportmate.desktop.generated.resources.event_form_choose_sport
import com.sportmate.desktop.generated.resources.events_retry
import com.sportmate.desktop.generated.resources.events_sport
import com.sportmate.desktop.generated.resources.events_sports_error
import com.sportmate.desktop.generated.resources.events_sports_loading
import com.sportmate.desktop.ui.event.EventFilterOption
import com.sportmate.desktop.ui.event.EventFilterSelector
import com.sportmate.desktop.ui.event.eventsErrorText
import org.jetbrains.compose.resources.stringResource

@Composable
internal fun EventEditorSportPanel(
    state: EventEditorUiState,
    sports: List<SportBo>,
    isLoading: Boolean,
    failure: NetworkResult.Failure?,
    onRetry: () -> Unit,
    onAction: (EventEditorAction) -> Unit,
) {
    val input = state.input ?: return
    SportMatePanel(modifier = Modifier.fillMaxWidth()) {
        Text(stringResource(Res.string.events_sport), style = MaterialTheme.typography.titleLarge)
        EventFilterSelector(
            label = stringResource(Res.string.events_sport),
            selectedLabel = sports.firstOrNull { it.id == input.sportId }?.name
                ?: stringResource(Res.string.event_form_choose_sport),
            options = sports.map { EventFilterOption(it.id, it.name, listOf(it.name, it.categoryName)) },
            onSelect = { onAction(EventEditorAction.SportChanged(it)) },
            modifier = Modifier.fillMaxWidth(),
            enabled = state.canEdit && !isLoading && sports.isNotEmpty(),
            searchable = true,
        )
        if (isLoading) Text(stringResource(Res.string.events_sports_loading))
        failure?.let {
            Text(stringResource(Res.string.events_sports_error, eventsErrorText(it.kind)), color = MaterialTheme.colorScheme.error)
            SportMateSecondaryButton(stringResource(Res.string.events_retry), onRetry, enabled = !isLoading && !state.isSaving)
        }
    }
}
