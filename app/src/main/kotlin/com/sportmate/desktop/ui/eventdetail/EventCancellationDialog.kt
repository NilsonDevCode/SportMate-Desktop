package com.sportmate.desktop.ui.eventdetail

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import com.sportmate.desktop.core.component.SportMatePrimaryButton
import com.sportmate.desktop.core.component.SportMateSecondaryButton
import com.sportmate.desktop.core.constant.EventFormConstant
import com.sportmate.desktop.core.theme.SportMateDimension
import com.sportmate.desktop.generated.resources.Res
import com.sportmate.desktop.generated.resources.event_cancel_confirm
import com.sportmate.desktop.generated.resources.event_cancel_heading
import com.sportmate.desktop.generated.resources.event_cancel_invalid
import com.sportmate.desktop.generated.resources.event_cancel_message
import com.sportmate.desktop.generated.resources.event_cancel_reason
import com.sportmate.desktop.generated.resources.event_form_back
import org.jetbrains.compose.resources.stringResource

@Composable
internal fun EventCancellationDialog(state: EventDetailUiState, onAction: (EventDetailAction) -> Unit) {
    val event = state.event ?: return
    AlertDialog(
        onDismissRequest = { onAction(EventDetailAction.DismissCancellation) },
        title = { Text(stringResource(Res.string.event_cancel_heading)) },
        text = {
            Column(verticalArrangement = Arrangement.spacedBy(SportMateDimension.spacingMedium)) {
                Text(stringResource(Res.string.event_cancel_message, event.title))
                OutlinedTextField(
                    value = state.cancellationReason,
                    onValueChange = { onAction(EventDetailAction.CancellationReasonChanged(it)) },
                    label = { Text(stringResource(Res.string.event_cancel_reason)) },
                    modifier = Modifier.fillMaxWidth(),
                    isError = state.isCancellationReasonInvalid,
                    minLines = EventFormConstant.REASON_MIN_LINES,
                    shape = MaterialTheme.shapes.medium,
                )
                if (state.isCancellationReasonInvalid) {
                    Text(stringResource(Res.string.event_cancel_invalid, EventFormConstant.MAX_REASON_LENGTH.toString()), color = MaterialTheme.colorScheme.error)
                }
            }
        },
        confirmButton = { SportMatePrimaryButton(stringResource(Res.string.event_cancel_confirm), { onAction(EventDetailAction.ConfirmCancellation) }) },
        dismissButton = { SportMateSecondaryButton(stringResource(Res.string.event_form_back), { onAction(EventDetailAction.DismissCancellation) }) },
    )
}
