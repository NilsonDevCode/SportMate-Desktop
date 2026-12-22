package com.sportmate.desktop.ui.eventeditor

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import com.sportmate.desktop.core.theme.SportMateDimension
import com.sportmate.desktop.domain.model.NetworkResult
import com.sportmate.desktop.domain.model.SportBo
import com.sportmate.desktop.generated.resources.Res
import com.sportmate.desktop.generated.resources.event_form_edit
import com.sportmate.desktop.generated.resources.nav_create_event
import com.sportmate.desktop.ui.event.EventMutationErrorPanel
import com.sportmate.desktop.ui.event.EventsLoadingPanel
import org.jetbrains.compose.resources.stringResource

@Composable
internal fun EventEditorScreen(
    state: EventEditorUiState,
    sports: List<SportBo>,
    isSportsLoading: Boolean,
    sportsFailure: NetworkResult.Failure?,
    onRetrySports: () -> Unit,
    onAction: (EventEditorAction) -> Unit,
    onBack: () -> Unit,
    modifier: Modifier = Modifier,
) {
    if (!state.isOpen) return
    if (state.isConfirmingSave) EventEditorConfirmDialog(state, onAction)
    Column(
        modifier = modifier.fillMaxSize().verticalScroll(rememberScrollState()).padding(SportMateDimension.spacingLarge),
        verticalArrangement = Arrangement.spacedBy(SportMateDimension.spacingMedium),
    ) {
        Text(stringResource(if (state.original == null) Res.string.nav_create_event else Res.string.event_form_edit), style = MaterialTheme.typography.headlineSmall)
        EventEditorActions(state, isSportsLoading, sports.isNotEmpty(), onBack, onAction)
        EventEditorValidationPanel(state.issues)
        if (state.isSaving) EventsLoadingPanel()
        if (state.conflict) EventEditorConflictPanel(state, sports, onAction)
        else state.failure?.let { EventMutationErrorPanel(it, state.isUncertain) }
        EventEditorFields(state, onAction)
        EventEditorSportPanel(state, sports, isSportsLoading, sportsFailure, onRetrySports, onAction)
        EventEditorTerritoryPanel(state, onAction)
        EventEditorSchedulePanel(state, onAction)
        EventEditorReasonPanel(state, onAction)
        EventEditorActions(state, isSportsLoading, sports.isNotEmpty(), onBack, onAction)
    }
}
