package com.sportmate.desktop.ui.eventeditor

import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import com.sportmate.desktop.core.component.SportMatePrimaryButton
import com.sportmate.desktop.core.component.SportMateSecondaryButton
import com.sportmate.desktop.generated.resources.Res
import com.sportmate.desktop.generated.resources.event_discard_confirm
import com.sportmate.desktop.generated.resources.event_discard_keep
import com.sportmate.desktop.generated.resources.event_discard_message
import com.sportmate.desktop.generated.resources.event_discard_title
import org.jetbrains.compose.resources.stringResource

@Composable
internal fun EventDiscardDialog(onDiscard: () -> Unit, onDismiss: () -> Unit) {
    AlertDialog(
        onDismissRequest = onDismiss,
        title = { Text(stringResource(Res.string.event_discard_title)) },
        text = { Text(stringResource(Res.string.event_discard_message)) },
        confirmButton = { SportMatePrimaryButton(stringResource(Res.string.event_discard_confirm), onDiscard) },
        dismissButton = { SportMateSecondaryButton(stringResource(Res.string.event_discard_keep), onDismiss) },
    )
}
