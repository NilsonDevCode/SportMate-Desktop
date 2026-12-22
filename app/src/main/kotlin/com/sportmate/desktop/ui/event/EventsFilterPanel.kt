package com.sportmate.desktop.ui.event

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import com.sportmate.desktop.core.component.SportMatePanel
import com.sportmate.desktop.core.component.SportMatePrimaryButton
import com.sportmate.desktop.core.component.SportMateSecondaryButton
import com.sportmate.desktop.core.component.SportMateTextField
import com.sportmate.desktop.core.theme.SportMateDimension
import com.sportmate.desktop.generated.resources.Res
import com.sportmate.desktop.generated.resources.events_apply
import com.sportmate.desktop.generated.resources.events_filter_pending
import com.sportmate.desktop.generated.resources.events_filter_title
import com.sportmate.desktop.generated.resources.events_refresh
import com.sportmate.desktop.generated.resources.events_reset
import com.sportmate.desktop.generated.resources.events_retry
import com.sportmate.desktop.generated.resources.events_search
import com.sportmate.desktop.generated.resources.events_sports_error
import com.sportmate.desktop.generated.resources.events_sports_loading
import org.jetbrains.compose.resources.stringResource

@Composable
internal fun EventsFilterPanel(state: EventsUiState, onAction: (EventsAction) -> Unit) {
    SportMatePanel(modifier = Modifier.fillMaxWidth()) {
        Text(stringResource(Res.string.events_filter_title), style = MaterialTheme.typography.titleLarge)
        SportMateTextField(
            value = state.draftFilter.text.orEmpty(),
            onValueChange = { onAction(EventsAction.SearchChanged(it)) },
            label = stringResource(Res.string.events_search),
            modifier = Modifier.fillMaxWidth(),
            enabled = !state.isSessionInvalid,
        )
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(SportMateDimension.spacingMedium),
            verticalAlignment = Alignment.Top,
        ) {
            EventSportSelector(state, onAction, Modifier.weight(SportMateDimension.EQUAL_PANEL_WEIGHT))
            EventLocalitySelector(state, onAction, Modifier.weight(SportMateDimension.EQUAL_PANEL_WEIGHT))
        }
        if (state.isHistory) HistoryDateFilterPanel(state, onAction)
        if (state.isSportsLoading) Text(stringResource(Res.string.events_sports_loading))
        state.sportsFailure?.let { failure ->
            Text(
                stringResource(Res.string.events_sports_error, eventsErrorText(failure.kind)),
                color = MaterialTheme.colorScheme.error,
                style = MaterialTheme.typography.bodyMedium,
            )
            SportMateSecondaryButton(
                text = stringResource(Res.string.events_retry),
                onClick = { onAction(EventsAction.RetrySports) },
                enabled = !state.isSportsLoading && !state.isSessionInvalid,
            )
        }
        Row(horizontalArrangement = Arrangement.spacedBy(SportMateDimension.spacingSmall)) {
            SportMatePrimaryButton(
                text = stringResource(Res.string.events_apply),
                onClick = { onAction(EventsAction.ApplyFilters) },
                enabled = state.hasPendingFilters && state.isHistoryDateRangeValid && !state.isSessionInvalid,
            )
            SportMateSecondaryButton(
                text = stringResource(Res.string.events_reset),
                onClick = { onAction(EventsAction.ResetFilters) },
                enabled = !state.isSessionInvalid,
            )
            SportMateSecondaryButton(
                text = stringResource(Res.string.events_refresh),
                onClick = { onAction(EventsAction.Refresh) },
                enabled = !state.isLoading && !state.isSessionInvalid && !state.hasPendingFilters,
            )
        }
        if (state.hasPendingFilters) {
            Text(stringResource(Res.string.events_filter_pending), style = MaterialTheme.typography.bodySmall)
        }
    }
}
