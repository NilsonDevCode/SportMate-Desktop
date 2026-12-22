package com.sportmate.desktop.ui.eventeditor

import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import com.sportmate.desktop.generated.resources.Res
import com.sportmate.desktop.generated.resources.event_form_choose_offset
import com.sportmate.desktop.generated.resources.event_form_dst_gap
import com.sportmate.desktop.generated.resources.event_form_dst_overlap
import com.sportmate.desktop.generated.resources.event_form_offset
import com.sportmate.desktop.ui.event.EventFilterOption
import com.sportmate.desktop.ui.event.EventFilterSelector
import org.jetbrains.compose.resources.stringResource

@Composable
internal fun EventEditorOffsetSelector(input: EventEditorInput, enabled: Boolean, onAction: (EventEditorAction) -> Unit) {
    if (input.date == null || input.time == null || input.zone == null) return
    val offsets = input.validOffsets
    when {
        offsets.isEmpty() -> Text(stringResource(Res.string.event_form_dst_gap), color = MaterialTheme.colorScheme.error)
        offsets.size > 1 -> {
            Text(stringResource(Res.string.event_form_dst_overlap), style = MaterialTheme.typography.bodyMedium)
            EventFilterSelector(
                label = stringResource(Res.string.event_form_offset),
                selectedLabel = input.offset?.id ?: stringResource(Res.string.event_form_choose_offset),
                options = offsets.map { EventFilterOption(it, it.id) },
                onSelect = { onAction(EventEditorAction.OffsetChanged(it)) },
                modifier = Modifier.fillMaxWidth(),
                enabled = enabled,
            )
        }
    }
}
