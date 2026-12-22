package com.sportmate.desktop.ui.event

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import com.sportmate.desktop.generated.resources.Res
import com.sportmate.desktop.generated.resources.events_all_sports
import com.sportmate.desktop.generated.resources.events_sport
import com.sportmate.desktop.generated.resources.events_sport_unknown
import org.jetbrains.compose.resources.stringResource

@Composable
internal fun EventSportSelector(
    state: EventsUiState,
    onAction: (EventsAction) -> Unit,
    modifier: Modifier = Modifier,
) {
    val allSports = stringResource(Res.string.events_all_sports)
    val selectedId = state.draftFilter.sportId
    val selectedLabel = if (selectedId == null) allSports else {
        state.sports.firstOrNull { it.id == selectedId }?.name
            ?: stringResource(Res.string.events_sport_unknown, selectedId.toString())
    }
    val options = buildList<EventFilterOption<Long?>> {
        add(EventFilterOption(null, allSports))
        state.sports.forEach { sport ->
            add(EventFilterOption(sport.id, sport.name, listOf(sport.name, sport.categoryName)))
        }
    }
    EventFilterSelector(
        label = stringResource(Res.string.events_sport),
        selectedLabel = selectedLabel,
        options = options,
        onSelect = { onAction(EventsAction.SportChanged(it)) },
        modifier = modifier,
        enabled = !state.isSportsLoading && !state.isSessionInvalid &&
            (state.sportsFailure == null || state.sports.isNotEmpty()),
        searchable = true,
    )
}
