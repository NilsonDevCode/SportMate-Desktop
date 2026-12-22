package com.sportmate.desktop.ui.eventeditor

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import com.sportmate.desktop.core.component.SportMatePrimaryButton
import com.sportmate.desktop.core.component.SportMateSecondaryButton
import com.sportmate.desktop.core.theme.SportMateDimension
import com.sportmate.desktop.generated.resources.Res
import com.sportmate.desktop.generated.resources.event_back_detail
import com.sportmate.desktop.generated.resources.event_back_list
import com.sportmate.desktop.generated.resources.event_form_publish
import com.sportmate.desktop.generated.resources.event_form_save
import com.sportmate.desktop.generated.resources.event_form_unsaved
import org.jetbrains.compose.resources.stringResource

@Composable
internal fun EventEditorActions(state: EventEditorUiState, isSportsLoading: Boolean, hasSports: Boolean, onBack: () -> Unit, onAction: (EventEditorAction) -> Unit) {
    Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(SportMateDimension.spacingMedium)) {
        SportMateSecondaryButton(
            text = stringResource(if (state.original == null) Res.string.event_back_list else Res.string.event_back_detail),
            onClick = onBack,
            enabled = !state.isSaving,
        )
        SportMatePrimaryButton(
            text = stringResource(if (state.original == null) Res.string.event_form_publish else Res.string.event_form_save),
            onClick = { onAction(EventEditorAction.RequestSave) },
            enabled = state.canRequestSave && !isSportsLoading && hasSports,
        )
    }
    if (state.isDirty && state.original != null) {
        Text(stringResource(Res.string.event_form_unsaved), style = MaterialTheme.typography.bodySmall)
    }
}
