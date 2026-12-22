package com.sportmate.desktop.ui.event

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import com.sportmate.desktop.core.theme.SportMateDimension
import com.sportmate.desktop.domain.model.EventBo
import com.sportmate.desktop.domain.model.NetworkFailureEnum
import com.sportmate.desktop.ui.eventdetail.EventDetailAction
import com.sportmate.desktop.ui.eventdetail.EventDetailScreen
import com.sportmate.desktop.ui.eventdetail.EventDetailUiState
import com.sportmate.desktop.ui.eventeditor.EventEditorAction
import com.sportmate.desktop.ui.eventeditor.EventEditorScreen
import com.sportmate.desktop.ui.eventeditor.EventEditorUiState

@Composable
internal fun EventsRoute(
    list: EventsUiState,
    detail: EventDetailUiState,
    editor: EventEditorUiState,
    onListAction: (EventsAction) -> Unit,
    onDetailAction: (EventDetailAction) -> Unit,
    onEditorAction: (EventEditorAction) -> Unit,
    onOpenEvent: (EventBo) -> Unit,
    onCreate: () -> Unit,
    onEdit: (EventBo) -> Unit,
    onBackFromDetail: () -> Unit,
    onBackFromEditor: () -> Unit,
    modifier: Modifier = Modifier,
) {
    when {
        list.isSessionInvalid || detail.isSessionInvalid || editor.isSessionInvalid -> {
            Column(modifier = modifier.fillMaxSize().padding(SportMateDimension.spacingLarge)) {
                EventsErrorPanel(NetworkFailureEnum.UNAUTHENTICATED) {}
            }
        }
        editor.isOpen -> EventEditorScreen(
            state = editor,
            sports = list.sports,
            isSportsLoading = list.isSportsLoading,
            sportsFailure = list.sportsFailure,
            onRetrySports = { onListAction(EventsAction.RetrySports) },
            onAction = onEditorAction,
            onBack = onBackFromEditor,
            modifier = modifier,
        )
        detail.eventId != null -> EventDetailScreen(detail, list.sports, onDetailAction, onEdit, onBackFromDetail, modifier)
        else -> EventsScreen(list, onListAction, modifier, onOpenEvent, onCreate)
    }
}
