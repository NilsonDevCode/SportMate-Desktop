package com.sportmate.desktop.ui.eventeditor

import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import com.sportmate.desktop.core.component.SportMatePrimaryButton
import com.sportmate.desktop.core.component.SportMateSecondaryButton
import com.sportmate.desktop.generated.resources.Res
import com.sportmate.desktop.generated.resources.event_form_back
import com.sportmate.desktop.generated.resources.event_form_confirm_publish
import com.sportmate.desktop.generated.resources.event_form_confirm_update
import com.sportmate.desktop.generated.resources.event_form_publish
import com.sportmate.desktop.generated.resources.event_form_publish_help
import com.sportmate.desktop.generated.resources.event_form_save
import com.sportmate.desktop.generated.resources.event_form_update_help
import org.jetbrains.compose.resources.stringResource

@Composable
internal fun EventEditorConfirmDialog(state: EventEditorUiState, onAction: (EventEditorAction) -> Unit) {
    AlertDialog(
        onDismissRequest = { onAction(EventEditorAction.DismissSave) },
        title = { Text(stringResource(if (state.original == null) Res.string.event_form_confirm_publish else Res.string.event_form_confirm_update)) },
        text = { Text(stringResource(if (state.original == null) Res.string.event_form_publish_help else Res.string.event_form_update_help)) },
        confirmButton = {
            SportMatePrimaryButton(
                text = stringResource(if (state.original == null) Res.string.event_form_publish else Res.string.event_form_save),
                onClick = { onAction(EventEditorAction.ConfirmSave) },
                enabled = !state.isSaving,
            )
        },
        dismissButton = {
            SportMateSecondaryButton(stringResource(Res.string.event_form_back), { onAction(EventEditorAction.DismissSave) })
        },
    )
}
