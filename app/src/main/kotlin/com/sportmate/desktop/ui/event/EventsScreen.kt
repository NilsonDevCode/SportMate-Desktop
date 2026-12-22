package com.sportmate.desktop.ui.event

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Modifier
import com.sportmate.desktop.core.component.SportMatePrimaryButton
import com.sportmate.desktop.core.constant.PageConstant
import com.sportmate.desktop.core.theme.SportMateDimension
import com.sportmate.desktop.domain.model.EventBo
import com.sportmate.desktop.domain.model.NetworkFailureEnum
import com.sportmate.desktop.generated.resources.Res
import com.sportmate.desktop.generated.resources.nav_create_event
import org.jetbrains.compose.resources.stringResource

@Composable
internal fun EventsScreen(
    state: EventsUiState,
    onAction: (EventsAction) -> Unit,
    modifier: Modifier = Modifier,
    onOpenEvent: (EventBo) -> Unit,
    onCreateEvent: () -> Unit,
) {
    if (state.pendingHistoryDeletion != null && !state.isSessionInvalid) HistoryDeleteDialog(state, onAction)
    val listState = rememberLazyListState()
    LaunchedEffect(state.appliedFilter, state.page?.page) {
        listState.scrollToItem(PageConstant.FIRST_PAGE)
    }
    Column(modifier = modifier.fillMaxSize()) {
        LazyColumn(
            modifier = Modifier.weight(SportMateDimension.EQUAL_PANEL_WEIGHT).fillMaxWidth(),
            state = listState,
            contentPadding = PaddingValues(SportMateDimension.spacingLarge),
            verticalArrangement = Arrangement.spacedBy(SportMateDimension.spacingMedium),
        ) {
            if (state.isDeletingHistory) {
                item { EventsLoadingPanel() }
                return@LazyColumn
            }
            if (!state.isHistory) {
                item {
                    SportMatePrimaryButton(
                        stringResource(Res.string.nav_create_event),
                        onCreateEvent,
                        enabled = !state.isSessionInvalid && !state.requiresCreationReconciliation,
                    )
                }
                if (state.requiresCreationReconciliation) item { EventUncertainCreationPanel(state, onAction) }
            }
            item { EventStatusSelector(state, onAction, Modifier.fillMaxWidth()) }
            item { EventsFilterPanel(state, onAction) }
            if (state.isHistory && !state.isSessionInvalid) {
                item { HistoryDeletionNotice(state) }
                if (state.page != null && state.failure == null) item { HistoryToolbar(state, onAction) }
            }
            when {
                state.isSessionInvalid -> item {
                    EventsErrorPanel(NetworkFailureEnum.UNAUTHENTICATED) {}
                }
                state.isLoading -> item { EventsLoadingPanel() }
                state.failure != null -> item {
                    EventsErrorPanel(state.failure.kind) { onAction(EventsAction.Refresh) }
                }
                state.page != null -> {
                    item { EventResultsHeader(state) }
                    if (state.visibleEvents.isEmpty()) {
                        item { EventsEmptyPanel(false) }
                    } else {
                        items(state.visibleEvents, key = { it.id }) { event ->
                            if (state.isHistory) HistoryEventCard(event, state, onAction) { onOpenEvent(event) }
                            else EventCard(event, state.sports.firstOrNull { it.id == event.sportId }) { onOpenEvent(event) }
                        }
                    }
                }
            }
        }
        if (!state.isSessionInvalid && !state.isDeletingHistory) EventPagination(state, onAction)
    }
}
