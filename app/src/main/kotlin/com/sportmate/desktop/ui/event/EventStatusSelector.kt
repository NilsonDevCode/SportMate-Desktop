package com.sportmate.desktop.ui.event

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import com.sportmate.desktop.domain.model.EventStatusEnum
import com.sportmate.desktop.generated.resources.Res
import com.sportmate.desktop.generated.resources.events_all_statuses
import com.sportmate.desktop.generated.resources.events_status_page
import org.jetbrains.compose.resources.stringResource

@Composable
internal fun EventStatusSelector(
    state: EventsUiState,
    onAction: (EventsAction) -> Unit,
    modifier: Modifier = Modifier,
) {
    val allStatuses = stringResource(Res.string.events_all_statuses)
    val published = eventStatusLabel(EventStatusEnum.PUBLISHED)
    val cancelled = eventStatusLabel(EventStatusEnum.CANCELLED)
    val options = listOf(
        EventFilterOption<EventStatusEnum?>(null, allStatuses),
        EventFilterOption<EventStatusEnum?>(EventStatusEnum.PUBLISHED, published),
        EventFilterOption<EventStatusEnum?>(EventStatusEnum.CANCELLED, cancelled),
    )
    val selected = state.statusFilter?.let { eventStatusLabel(it) } ?: allStatuses
    EventFilterSelector(
        label = stringResource(Res.string.events_status_page),
        selectedLabel = selected,
        options = options,
        onSelect = { onAction(EventsAction.StatusChanged(it)) },
        modifier = modifier,
    )
}
