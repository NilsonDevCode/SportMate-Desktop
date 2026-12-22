package com.sportmate.desktop.ui.event

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import com.sportmate.desktop.core.component.SportMateTextField
import com.sportmate.desktop.core.theme.SportMateDimension
import com.sportmate.desktop.generated.resources.Res
import com.sportmate.desktop.generated.resources.history_date_from
import com.sportmate.desktop.generated.resources.history_date_to
import com.sportmate.desktop.generated.resources.history_date_zone
import com.sportmate.desktop.generated.resources.history_date_invalid
import com.sportmate.desktop.generated.resources.history_date_hint
import com.sportmate.desktop.ui.eventeditor.eventZoneLabel
import com.sportmate.desktop.ui.eventeditor.eventZoneOptions
import org.jetbrains.compose.resources.stringResource

@Composable
internal fun HistoryDateFilterPanel(state: EventsUiState, onAction: (EventsAction) -> Unit) {
    val enabled = !state.isSessionInvalid && !state.isDeletingHistory
    Column(verticalArrangement = Arrangement.spacedBy(SportMateDimension.spacingSmall)) {
        Text(stringResource(Res.string.history_date_hint), style = MaterialTheme.typography.bodySmall)
        Row(horizontalArrangement = Arrangement.spacedBy(SportMateDimension.spacingMedium), modifier = Modifier.fillMaxWidth()) {
            SportMateTextField(
                value = state.historyDates.fromDate,
                onValueChange = { onAction(EventsAction.HistoryFromChanged(it)) },
                label = stringResource(Res.string.history_date_from),
                modifier = Modifier.weight(SportMateDimension.EQUAL_PANEL_WEIGHT), enabled = enabled,
            )
            SportMateTextField(
                value = state.historyDates.toDate,
                onValueChange = { onAction(EventsAction.HistoryToChanged(it)) },
                label = stringResource(Res.string.history_date_to),
                modifier = Modifier.weight(SportMateDimension.EQUAL_PANEL_WEIGHT), enabled = enabled,
            )
        }
        EventFilterSelector(
            label = stringResource(Res.string.history_date_zone),
            selectedLabel = eventZoneLabel(state.historyDates.zone),
            options = eventZoneOptions(),
            onSelect = { onAction(EventsAction.HistoryZoneChanged(it)) },
            enabled = enabled,
            modifier = Modifier.fillMaxWidth(),
        )
        if (!state.isHistoryDateRangeValid) {
            Text(stringResource(Res.string.history_date_invalid), color = MaterialTheme.colorScheme.error,
                style = MaterialTheme.typography.bodySmall)
        }
    }
}
