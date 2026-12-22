package com.sportmate.desktop.ui.event

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.material3.Checkbox
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import com.sportmate.desktop.core.component.SportMateSecondaryButton
import com.sportmate.desktop.core.theme.SportMateDimension
import com.sportmate.desktop.domain.model.EventBo
import com.sportmate.desktop.generated.resources.Res
import com.sportmate.desktop.generated.resources.history_delete_single
import com.sportmate.desktop.generated.resources.history_select_event
import org.jetbrains.compose.resources.stringResource

@Composable
internal fun HistoryEventActions(event: EventBo, state: EventsUiState, onAction: (EventsAction) -> Unit) {
    val label = stringResource(Res.string.history_select_event, event.title)
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.spacedBy(SportMateDimension.spacingSmall),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        Checkbox(
            checked = event.id in state.selectedHistoryIds,
            onCheckedChange = { onAction(EventsAction.ToggleHistorySelection(event.id)) },
            enabled = state.canDeleteHistory,
            modifier = Modifier.semantics { contentDescription = label },
        )
        Text(label, modifier = Modifier.weight(SportMateDimension.EQUAL_PANEL_WEIGHT))
        SportMateSecondaryButton(
            text = stringResource(Res.string.history_delete_single),
            onClick = { onAction(EventsAction.RequestHistoryDelete(event.id)) },
            enabled = state.canDeleteHistory,
        )
    }
}
