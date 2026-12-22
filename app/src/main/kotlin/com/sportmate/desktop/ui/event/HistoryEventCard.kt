package com.sportmate.desktop.ui.event

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.runtime.Composable
import com.sportmate.desktop.core.theme.SportMateDimension
import com.sportmate.desktop.domain.model.EventBo

@Composable
internal fun HistoryEventCard(event: EventBo, state: EventsUiState, onAction: (EventsAction) -> Unit, onOpen: () -> Unit) {
    Column(verticalArrangement = Arrangement.spacedBy(SportMateDimension.spacingExtraSmall)) {
        EventCard(event, state.sports.firstOrNull { it.id == event.sportId }, onOpen)
        HistoryEventActions(event, state, onAction)
    }
}
