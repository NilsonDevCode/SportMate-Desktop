package com.sportmate.desktop.ui.event

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import com.sportmate.desktop.core.component.SportMatePanel
import com.sportmate.desktop.core.component.SportMateSecondaryButton
import com.sportmate.desktop.core.theme.SportMateDimension
import com.sportmate.desktop.domain.model.EventHistoryScopeEnum
import com.sportmate.desktop.domain.model.EventStatusEnum
import com.sportmate.desktop.generated.resources.Res
import com.sportmate.desktop.generated.resources.history_selection_count
import com.sportmate.desktop.generated.resources.history_delete_selected
import com.sportmate.desktop.generated.resources.history_clear_completed
import com.sportmate.desktop.generated.resources.history_clear_cancelled
import com.sportmate.desktop.generated.resources.history_clear_all
import com.sportmate.desktop.generated.resources.history_clear_hint
import org.jetbrains.compose.resources.stringResource

@Composable
internal fun HistoryToolbar(state: EventsUiState, onAction: (EventsAction) -> Unit) {
    val cancelled = state.statusFilter == EventStatusEnum.CANCELLED
    val scope = if (cancelled) EventHistoryScopeEnum.CANCELLED else EventHistoryScopeEnum.COMPLETED
    SportMatePanel(modifier = Modifier.fillMaxWidth()) {
        Column(verticalArrangement = Arrangement.spacedBy(SportMateDimension.spacingSmall)) {
            Text(stringResource(Res.string.history_selection_count, state.selectedHistoryIds.size.toString()),
                style = MaterialTheme.typography.bodyMedium)
            SportMateSecondaryButton(
                text = stringResource(Res.string.history_delete_selected),
                onClick = { onAction(EventsAction.RequestSelectedHistoryDeletion) },
                enabled = state.canDeleteHistory && state.selectedHistoryIds.isNotEmpty(),
            )
            Row(horizontalArrangement = Arrangement.spacedBy(SportMateDimension.spacingSmall)) {
                SportMateSecondaryButton(
                    text = stringResource(if (cancelled) Res.string.history_clear_cancelled else Res.string.history_clear_completed),
                    onClick = { onAction(EventsAction.RequestHistoryClear(scope)) },
                    enabled = state.canDeleteHistory,
                )
                SportMateSecondaryButton(
                    text = stringResource(Res.string.history_clear_all),
                    onClick = { onAction(EventsAction.RequestHistoryClear(EventHistoryScopeEnum.ALL)) },
                    enabled = state.canDeleteHistory,
                )
            }
            Text(stringResource(Res.string.history_clear_hint), style = MaterialTheme.typography.bodySmall)
        }
    }
}
