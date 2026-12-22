package com.sportmate.desktop.ui.eventeditor

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import com.sportmate.desktop.core.component.SportMatePanel
import com.sportmate.desktop.core.theme.SportMateDimension
import com.sportmate.desktop.generated.resources.Res
import com.sportmate.desktop.generated.resources.event_form_choose_zone
import com.sportmate.desktop.generated.resources.event_form_schedule
import com.sportmate.desktop.generated.resources.event_form_zone
import com.sportmate.desktop.generated.resources.event_form_zone_help
import com.sportmate.desktop.generated.resources.event_form_zone_value
import com.sportmate.desktop.ui.event.EventFilterSelector
import com.sportmate.desktop.generated.resources.event_schedule_start
import org.jetbrains.compose.resources.stringResource

@Composable
internal fun EventEditorSchedulePanel(state: EventEditorUiState, onAction: (EventEditorAction) -> Unit) {
    val input = state.input ?: return
    SportMatePanel(modifier = Modifier.fillMaxWidth()) {
        Text(stringResource(Res.string.event_form_schedule), style = MaterialTheme.typography.titleLarge)
        if (state.original == null) {
            EventFilterSelector(
                label = stringResource(Res.string.event_form_zone),
                selectedLabel = if (input.zone == null) stringResource(Res.string.event_form_choose_zone) else eventZoneLabel(input.zone),
                options = eventZoneOptions(),
                onSelect = { onAction(EventEditorAction.ZoneChanged(it)) },
                modifier = Modifier.fillMaxWidth(),
                enabled = state.canEdit,
            )
            Text(stringResource(Res.string.event_form_zone_help), style = MaterialTheme.typography.bodySmall)
        } else {
            Text(stringResource(Res.string.event_form_zone_value, input.zone?.id.orEmpty()))
        }
        Text(stringResource(Res.string.event_schedule_start), style = MaterialTheme.typography.titleMedium)
        Row(horizontalArrangement = Arrangement.spacedBy(SportMateDimension.spacingMedium)) {
            EventEditorDateField(input.date, state.canEdit, { onAction(EventEditorAction.DateChanged(it)) }, Modifier.weight(SportMateDimension.EQUAL_PANEL_WEIGHT))
            EventEditorTimeField(input.time, state.canEdit, { onAction(EventEditorAction.TimeChanged(it)) }, Modifier.weight(SportMateDimension.EQUAL_PANEL_WEIGHT))
        }
        EventEditorOffsetSelector(input, state.canEdit, onAction)
        EventEditorEndSchedule(state, onAction)
    }
}
