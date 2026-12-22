package com.sportmate.desktop.ui.eventdetail

import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import com.sportmate.desktop.core.component.SportMatePrimaryButton
import com.sportmate.desktop.core.component.SportMateSecondaryButton
import com.sportmate.desktop.generated.resources.Res
import com.sportmate.desktop.generated.resources.event_form_back
import com.sportmate.desktop.generated.resources.participant_expel
import com.sportmate.desktop.generated.resources.participant_expulsion_heading
import com.sportmate.desktop.generated.resources.participant_expulsion_message
import org.jetbrains.compose.resources.stringResource

@Composable
internal fun ParticipantExpulsionDialog(state: EventDetailUiState, onAction: (EventDetailAction) -> Unit) {
    val participant = state.expulsionTarget ?: return
    AlertDialog(
        onDismissRequest = { onAction(EventDetailAction.DismissExpulsion) },
        title = { Text(stringResource(Res.string.participant_expulsion_heading)) },
        text = { Text(stringResource(Res.string.participant_expulsion_message, participant.firstName, participant.lastName)) },
        confirmButton = {
            SportMatePrimaryButton(stringResource(Res.string.participant_expel), { onAction(EventDetailAction.ConfirmExpulsion) }, enabled = state.canExpel(participant))
        },
        dismissButton = {
            SportMateSecondaryButton(stringResource(Res.string.event_form_back), { onAction(EventDetailAction.DismissExpulsion) })
        },
    )
}
