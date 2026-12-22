package com.sportmate.desktop.ui.event

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import com.sportmate.desktop.domain.model.EventStatusEnum
import com.sportmate.desktop.generated.resources.Res
import com.sportmate.desktop.generated.resources.events_status_page
import org.jetbrains.compose.resources.stringResource

@Composable
internal fun EventStatusSelector(
    state: EventsUiState,
    onAction: (EventsAction) -> Unit,
    modifier: Modifier = Modifier,
) {
    val statuses = if (state.isHistory) listOf(EventStatusEnum.COMPLETED, EventStatusEnum.CANCELLED)
        else listOf(EventStatusEnum.PUBLISHED, EventStatusEnum.IN_PROGRESS)
    val options = statuses.map { EventFilterOption<EventStatusEnum?>(it, eventStatusLabel(it)) }
    val selected = eventStatusLabel(state.statusFilter)
    EventFilterSelector(
        label = stringResource(Res.string.events_status_page),
        selectedLabel = selected,
        options = options,
        onSelect = { onAction(EventsAction.StatusChanged(it)) },
        modifier = modifier,
        enabled = !state.isSessionInvalid,
    )
}
