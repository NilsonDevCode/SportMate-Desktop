package com.sportmate.desktop.ui.event

import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import com.sportmate.desktop.core.component.SportMatePanel
import com.sportmate.desktop.core.component.SportMateSecondaryButton
import com.sportmate.desktop.generated.resources.Res
import com.sportmate.desktop.generated.resources.event_creation_acknowledge
import com.sportmate.desktop.generated.resources.event_creation_reconcile
import com.sportmate.desktop.generated.resources.event_mutation_uncertain_title
import org.jetbrains.compose.resources.stringResource

@Composable
internal fun EventUncertainCreationPanel(state: EventsUiState, onAction: (EventsAction) -> Unit) {
    SportMatePanel(modifier = Modifier.fillMaxWidth()) {
        Text(stringResource(Res.string.event_mutation_uncertain_title), style = MaterialTheme.typography.titleLarge, color = MaterialTheme.colorScheme.error)
        Text(stringResource(Res.string.event_creation_reconcile))
        SportMateSecondaryButton(
            stringResource(Res.string.event_creation_acknowledge),
            { onAction(EventsAction.AcknowledgeUncertainCreation) },
            enabled = !state.isLoading && state.failure == null && state.page != null && !state.isSessionInvalid,
        )
    }
}
