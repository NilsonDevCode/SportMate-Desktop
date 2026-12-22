package com.sportmate.desktop.ui.event

import androidx.compose.material3.AlertDialog
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import com.sportmate.desktop.domain.model.EventHistoryDeletionBo
import com.sportmate.desktop.domain.model.EventHistoryScopeEnum
import com.sportmate.desktop.generated.resources.Res
import com.sportmate.desktop.generated.resources.history_confirm_title
import com.sportmate.desktop.generated.resources.history_confirm_single
import com.sportmate.desktop.generated.resources.history_confirm_selection
import com.sportmate.desktop.generated.resources.history_confirm_completed
import com.sportmate.desktop.generated.resources.history_confirm_cancelled
import com.sportmate.desktop.generated.resources.history_confirm_all
import com.sportmate.desktop.generated.resources.history_confirm_delete
import com.sportmate.desktop.generated.resources.history_confirm_back
import org.jetbrains.compose.resources.stringResource

@Composable
internal fun HistoryDeleteDialog(state: EventsUiState, onAction: (EventsAction) -> Unit) {
    val deletion = state.pendingHistoryDeletion ?: return
    val description = when (deletion) {
        is EventHistoryDeletionBo.Single -> stringResource(Res.string.history_confirm_single,
            state.visibleEvents.firstOrNull { it.id == deletion.eventId }?.title ?: deletion.eventId)
        is EventHistoryDeletionBo.Selection -> stringResource(Res.string.history_confirm_selection, deletion.eventIds.size.toString())
        is EventHistoryDeletionBo.Clear -> stringResource(when (deletion.scope) {
            EventHistoryScopeEnum.COMPLETED -> Res.string.history_confirm_completed
            EventHistoryScopeEnum.CANCELLED -> Res.string.history_confirm_cancelled
            EventHistoryScopeEnum.ALL -> Res.string.history_confirm_all
        })
    }
    AlertDialog(
        onDismissRequest = { onAction(EventsAction.DismissHistoryDeletion) },
        title = { Text(stringResource(Res.string.history_confirm_title)) },
        text = { Text(description) },
        dismissButton = {
            TextButton(onClick = { onAction(EventsAction.DismissHistoryDeletion) }) {
                Text(stringResource(Res.string.history_confirm_back))
            }
        },
        confirmButton = {
            TextButton(onClick = { onAction(EventsAction.ConfirmHistoryDeletion) }, enabled = state.canDeleteHistory) {
                Text(stringResource(Res.string.history_confirm_delete), color = MaterialTheme.colorScheme.error)
            }
        },
    )
}
