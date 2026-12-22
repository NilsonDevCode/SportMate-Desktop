package com.sportmate.desktop.ui.event

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import com.sportmate.desktop.core.theme.SportMateDimension
import com.sportmate.desktop.generated.resources.Res
import com.sportmate.desktop.generated.resources.events_page_results
import com.sportmate.desktop.generated.resources.events_results
import com.sportmate.desktop.generated.resources.events_status_page_hint
import org.jetbrains.compose.resources.stringResource

@Composable
internal fun EventResultsHeader(state: EventsUiState, onAction: (EventsAction) -> Unit) {
    val page = state.page ?: return
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.spacedBy(SportMateDimension.spacingMedium),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        Column(
            modifier = Modifier.weight(SportMateDimension.EQUAL_PANEL_WEIGHT),
            verticalArrangement = Arrangement.spacedBy(SportMateDimension.spacingExtraSmall),
        ) {
            Text(stringResource(Res.string.events_results, page.totalElements.toString()), style = MaterialTheme.typography.titleLarge)
            Text(stringResource(Res.string.events_page_results, state.visibleEvents.size.toString(), page.events.size.toString()), style = MaterialTheme.typography.bodySmall)
            if (state.statusFilter != null) {
                Text(stringResource(Res.string.events_status_page_hint), style = MaterialTheme.typography.bodySmall)
            }
        }
        EventStatusSelector(state, onAction, Modifier.weight(SportMateDimension.EQUAL_PANEL_WEIGHT))
    }
}
