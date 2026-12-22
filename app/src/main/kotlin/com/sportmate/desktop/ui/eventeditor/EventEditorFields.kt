package com.sportmate.desktop.ui.eventeditor

import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import com.sportmate.desktop.core.component.SportMatePanel
import com.sportmate.desktop.core.component.SportMateTextField
import com.sportmate.desktop.core.constant.EventFormConstant
import com.sportmate.desktop.domain.model.EventDraftIssueEnum
import com.sportmate.desktop.generated.resources.Res
import com.sportmate.desktop.generated.resources.event_form_capacity
import com.sportmate.desktop.generated.resources.event_form_description
import com.sportmate.desktop.generated.resources.event_form_information
import com.sportmate.desktop.generated.resources.event_form_occupied
import com.sportmate.desktop.generated.resources.event_form_title
import org.jetbrains.compose.resources.stringResource

@Composable
internal fun EventEditorFields(state: EventEditorUiState, onAction: (EventEditorAction) -> Unit) {
    val input = state.input ?: return
    SportMatePanel(modifier = Modifier.fillMaxWidth()) {
        Text(stringResource(Res.string.event_form_information), style = MaterialTheme.typography.titleLarge)
        SportMateTextField(
            value = input.title,
            onValueChange = { onAction(EventEditorAction.TitleChanged(it)) },
            label = stringResource(Res.string.event_form_title),
            modifier = Modifier.fillMaxWidth(),
            enabled = state.canEdit,
            isError = EventDraftIssueEnum.TITLE in state.issues,
        )
        OutlinedTextField(
            value = input.description,
            onValueChange = { onAction(EventEditorAction.DescriptionChanged(it)) },
            label = { Text(stringResource(Res.string.event_form_description)) },
            modifier = Modifier.fillMaxWidth(),
            enabled = state.canEdit,
            isError = EventDraftIssueEnum.DESCRIPTION in state.issues,
            minLines = EventFormConstant.DESCRIPTION_MIN_LINES,
            shape = MaterialTheme.shapes.medium,
        )
        SportMateTextField(
            value = input.capacity,
            onValueChange = { onAction(EventEditorAction.CapacityChanged(it)) },
            label = stringResource(Res.string.event_form_capacity),
            modifier = Modifier.fillMaxWidth(),
            enabled = state.canEdit,
            isError = EventDraftIssueEnum.CAPACITY in state.issues || EventDraftIssueEnum.OCCUPIED_CAPACITY in state.issues,
        )
        state.original?.let {
            Text(stringResource(Res.string.event_form_occupied, it.occupiedPlaces.toString()), style = MaterialTheme.typography.bodyMedium)
        }
    }
}
