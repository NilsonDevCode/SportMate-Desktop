package com.sportmate.desktop.ui.eventdetail

import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import com.sportmate.desktop.core.component.SportMatePanel
import com.sportmate.desktop.domain.model.EventMutationFailurePolicy
import com.sportmate.desktop.generated.resources.Res
import com.sportmate.desktop.generated.resources.event_cancel_success
import com.sportmate.desktop.generated.resources.event_form_saved
import com.sportmate.desktop.generated.resources.participant_expulsion_success
import com.sportmate.desktop.ui.event.EventMutationErrorPanel
import org.jetbrains.compose.resources.stringResource

@Composable
internal fun EventDetailNotice(state: EventDetailUiState) {
    if (state.wasSaved || state.wasCancelled) {
        SportMatePanel(modifier = Modifier.fillMaxWidth()) {
            Text(stringResource(if (state.wasCancelled) Res.string.event_cancel_success else Res.string.event_form_saved), style = MaterialTheme.typography.titleMedium)
        }
    }
    if (state.wasExpelled) {
        SportMatePanel(modifier = Modifier.fillMaxWidth()) {
            Text(stringResource(Res.string.participant_expulsion_success), style = MaterialTheme.typography.titleMedium)
        }
    }
    state.expulsionFailure?.let { EventMutationErrorPanel(it, EventMutationFailurePolicy.isUncertain(it)) }
    state.cancellationFailure?.let { EventMutationErrorPanel(it, EventMutationFailurePolicy.isUncertain(it)) }
}
