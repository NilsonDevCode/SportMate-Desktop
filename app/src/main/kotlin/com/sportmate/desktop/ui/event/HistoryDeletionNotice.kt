package com.sportmate.desktop.ui.event

import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import com.sportmate.desktop.core.component.SportMatePanel
import com.sportmate.desktop.domain.model.EventMutationFailurePolicy
import com.sportmate.desktop.generated.resources.Res
import com.sportmate.desktop.generated.resources.history_delete_success
import com.sportmate.desktop.generated.resources.history_delete_uncertain
import org.jetbrains.compose.resources.stringResource

@Composable
internal fun HistoryDeletionNotice(state: EventsUiState) {
    if (state.historyDeletionSucceeded) {
        SportMatePanel(modifier = Modifier.fillMaxWidth()) {
            Text(stringResource(Res.string.history_delete_success), style = MaterialTheme.typography.titleMedium)
        }
    }
    state.historyDeletionFailure?.let { failure ->
        SportMatePanel(modifier = Modifier.fillMaxWidth()) {
            Text(eventsErrorText(failure.kind), color = MaterialTheme.colorScheme.error)
            if (EventMutationFailurePolicy.isUncertain(failure)) {
                Text(stringResource(Res.string.history_delete_uncertain))
            }
        }
    }
}
