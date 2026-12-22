package com.sportmate.desktop.ui.eventeditor

import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import com.sportmate.desktop.core.component.SportMatePanel
import com.sportmate.desktop.core.constant.EventFormConstant
import com.sportmate.desktop.domain.model.EventDraftIssueEnum
import com.sportmate.desktop.generated.resources.Res
import com.sportmate.desktop.generated.resources.event_form_change_reason
import com.sportmate.desktop.generated.resources.event_form_reason_optional
import com.sportmate.desktop.generated.resources.event_form_reason_required
import com.sportmate.desktop.generated.resources.event_form_reconfirmation_help
import org.jetbrains.compose.resources.stringResource

@Composable
internal fun EventEditorReasonPanel(state: EventEditorUiState, onAction: (EventEditorAction) -> Unit) {
    val input = state.input ?: return
    if (state.original == null) return
    SportMatePanel(modifier = Modifier.fillMaxWidth()) {
        Text(stringResource(Res.string.event_form_change_reason), style = MaterialTheme.typography.titleLarge)
        Text(stringResource(Res.string.event_form_reconfirmation_help), style = MaterialTheme.typography.bodyMedium)
        OutlinedTextField(
            value = input.changeReason,
            onValueChange = { onAction(EventEditorAction.ReasonChanged(it)) },
            label = { Text(stringResource(if (state.requiresReason) Res.string.event_form_reason_required else Res.string.event_form_reason_optional)) },
            enabled = state.canEdit,
            modifier = Modifier.fillMaxWidth(),
            isError = EventDraftIssueEnum.CHANGE_REASON in state.issues,
            minLines = EventFormConstant.REASON_MIN_LINES,
            shape = MaterialTheme.shapes.medium,
        )
    }
}
