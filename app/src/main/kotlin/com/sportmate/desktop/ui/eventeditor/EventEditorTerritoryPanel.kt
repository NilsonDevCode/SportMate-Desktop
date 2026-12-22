package com.sportmate.desktop.ui.eventeditor

import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import com.sportmate.desktop.core.component.SportMatePanel
import com.sportmate.desktop.core.component.SportMateTextField
import com.sportmate.desktop.domain.model.EventDraftIssueEnum
import com.sportmate.desktop.domain.model.MunicipalEventScope
import com.sportmate.desktop.domain.model.MunicipalManagementScopeEnum
import com.sportmate.desktop.generated.resources.Res
import com.sportmate.desktop.generated.resources.event_form_choose_locality
import com.sportmate.desktop.generated.resources.event_form_maps_help
import com.sportmate.desktop.generated.resources.event_form_maps_url
import com.sportmate.desktop.generated.resources.event_form_municipality
import com.sportmate.desktop.generated.resources.event_form_territory
import com.sportmate.desktop.generated.resources.events_locality
import com.sportmate.desktop.generated.resources.events_locality_fixed
import com.sportmate.desktop.generated.resources.events_locality_unknown
import com.sportmate.desktop.ui.event.EventFilterOption
import com.sportmate.desktop.ui.event.EventFilterSelector
import org.jetbrains.compose.resources.stringResource

@Composable
internal fun EventEditorTerritoryPanel(state: EventEditorUiState, onAction: (EventEditorAction) -> Unit) {
    val input = state.input ?: return
    SportMatePanel(modifier = Modifier.fillMaxWidth()) {
        Text(stringResource(Res.string.event_form_territory), style = MaterialTheme.typography.titleLarge)
        Text(stringResource(Res.string.event_form_municipality, state.context.municipalityName), style = MaterialTheme.typography.bodyLarge)
        if (state.context.managementScope == MunicipalManagementScopeEnum.LOCALITY) {
            Text(stringResource(Res.string.events_locality_fixed), style = MaterialTheme.typography.labelMedium)
            Text(state.context.assignedLocality?.name ?: stringResource(Res.string.events_locality_unknown))
        } else {
            EventFilterSelector(
                label = stringResource(Res.string.events_locality),
                selectedLabel = state.context.localities.firstOrNull { it.id == input.localityId }?.name
                    ?: stringResource(Res.string.event_form_choose_locality),
                options = state.context.localities.filter { MunicipalEventScope.allowsLocality(state.context, it.id) }
                    .sortedBy { it.name }.map { EventFilterOption(it.id, it.name) },
                onSelect = { onAction(EventEditorAction.LocalityChanged(it)) },
                modifier = Modifier.fillMaxWidth(),
                enabled = state.canEdit,
                searchable = true,
            )
        }
        SportMateTextField(
            value = input.mapsUrl,
            onValueChange = { onAction(EventEditorAction.MapsChanged(it)) },
            label = stringResource(Res.string.event_form_maps_url),
            modifier = Modifier.fillMaxWidth(),
            enabled = state.canEdit,
            isError = EventDraftIssueEnum.MAPS_URL in state.issues,
        )
        Text(stringResource(Res.string.event_form_maps_help), style = MaterialTheme.typography.bodySmall)
    }
}
