package com.sportmate.desktop.ui.event

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import com.sportmate.desktop.core.theme.SportMateDimension
import com.sportmate.desktop.generated.resources.Res
import com.sportmate.desktop.generated.resources.events_all_localities
import com.sportmate.desktop.generated.resources.events_locality
import com.sportmate.desktop.generated.resources.events_locality_fixed
import com.sportmate.desktop.generated.resources.events_locality_unknown
import org.jetbrains.compose.resources.stringResource

@Composable
internal fun EventLocalitySelector(
    state: EventsUiState,
    onAction: (EventsAction) -> Unit,
    modifier: Modifier = Modifier,
) {
    val allLocalities = stringResource(Res.string.events_all_localities)
    val unknownLocality = stringResource(Res.string.events_locality_unknown)
    val selectedId = state.draftFilter.localityId
    val selectedLabel = if (selectedId == null) allLocalities else {
        state.context.localities.firstOrNull { it.id == selectedId }?.name ?: unknownLocality
    }
    if (state.canChooseLocality) {
        val options = buildList<EventFilterOption<Long?>> {
            add(EventFilterOption(null, allLocalities))
            state.context.localities.sortedBy { it.name }.forEach { locality ->
                add(EventFilterOption(locality.id, locality.name))
            }
        }
        EventFilterSelector(
            label = stringResource(Res.string.events_locality),
            selectedLabel = selectedLabel,
            options = options,
            onSelect = { onAction(EventsAction.LocalityChanged(it)) },
            modifier = modifier,
            enabled = !state.isSessionInvalid,
            searchable = true,
        )
    } else {
        Column(modifier = modifier, verticalArrangement = Arrangement.spacedBy(SportMateDimension.spacingExtraSmall)) {
            Text(stringResource(Res.string.events_locality_fixed), style = MaterialTheme.typography.labelMedium)
            Text(state.context.assignedLocality?.name ?: unknownLocality, style = MaterialTheme.typography.titleMedium)
        }
    }
}
