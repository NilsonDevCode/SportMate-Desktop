package com.sportmate.desktop.ui.eventeditor

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import com.sportmate.desktop.core.theme.SportMateDimension
import com.sportmate.desktop.generated.resources.Res
import com.sportmate.desktop.generated.resources.event_schedule_end
import org.jetbrains.compose.resources.stringResource

@Composable
internal fun EventEditorEndSchedule(state: EventEditorUiState, onAction: (EventEditorAction) -> Unit) {
    val input = state.input ?: return
    Text(stringResource(Res.string.event_schedule_end), style = MaterialTheme.typography.titleMedium)
    Row(horizontalArrangement = Arrangement.spacedBy(SportMateDimension.spacingMedium)) {
        EventEditorDateField(input.endDate, state.canEdit, { onAction(EventEditorAction.EndDateChanged(it)) }, Modifier.weight(SportMateDimension.EQUAL_PANEL_WEIGHT))
        EventEditorTimeField(input.endTime, state.canEdit, { onAction(EventEditorAction.EndTimeChanged(it)) }, Modifier.weight(SportMateDimension.EQUAL_PANEL_WEIGHT))
    }
    EventEditorOffsetSelector(
        input.copy(date = input.endDate, time = input.endTime, offset = input.endOffset),
        state.canEdit,
        { action -> if (action is EventEditorAction.OffsetChanged) onAction(EventEditorAction.EndOffsetChanged(action.value)) },
    )
}
