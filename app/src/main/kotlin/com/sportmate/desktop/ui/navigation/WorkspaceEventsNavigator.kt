package com.sportmate.desktop.ui.navigation

import com.sportmate.desktop.domain.model.EventBo
import com.sportmate.desktop.ui.event.EventsViewModel
import com.sportmate.desktop.ui.eventdetail.EventDetailViewModel
import com.sportmate.desktop.ui.eventeditor.EventEditorViewModel

internal class WorkspaceEventsNavigator(
    private val events: EventsViewModel,
    private val detail: EventDetailViewModel,
    private val editor: EventEditorViewModel,
) {
    val isMutationInProgress: Boolean get() = editor.uiState.value.isSaving ||
        editor.uiState.value.savedEvent != null || detail.uiState.value.isMutating || events.uiState.value.isDeletingHistory

    val requiresDiscardConfirmation: Boolean get() = editor.uiState.value.let {
        it.isOpen && it.isDirty && !it.isUncertain && it.savedEvent == null
    }

    fun navigate(destination: WorkspaceDestinationEnum, onNavigate: (WorkspaceDestinationEnum) -> Unit) {
        if (isMutationInProgress) return
        reconcileBeforeLeaving()
        consumeDetailRefresh()
        editor.close()
        detail.close()
        val next = if (destination == WorkspaceDestinationEnum.CREATE_EVENT &&
            events.uiState.value.requiresCreationReconciliation) WorkspaceDestinationEnum.EVENTS else destination
        events.setHistoryMode(next == WorkspaceDestinationEnum.HISTORY)
        if (next == WorkspaceDestinationEnum.CREATE_EVENT) editor.open()
        onNavigate(next)
    }

    private fun reconcileBeforeLeaving() {
        val state = editor.uiState.value
        if (!state.isUncertain && !state.conflict) return
        if (state.original == null && state.isUncertain) events.markUncertainCreation()
        else events.refreshAfterMutation()
    }

    fun openDetail(event: EventBo) {
        if (isMutationInProgress) return
        consumeDetailRefresh()
        editor.close()
        detail.open(event.id)
    }

    fun edit(event: EventBo) {
        if (!isMutationInProgress && detail.uiState.value.canManage) editor.open(event)
    }

    fun backFromDetail() {
        if (isMutationInProgress) return
        consumeDetailRefresh()
        detail.close()
    }

    fun backFromEditor(onNavigate: (WorkspaceDestinationEnum) -> Unit) {
        if (isMutationInProgress) return
        val state = editor.uiState.value
        val original = state.original
        if (original == null) {
            navigate(WorkspaceDestinationEnum.EVENTS, onNavigate)
        } else {
            reconcileBeforeLeaving()
            editor.close()
            if (state.conflict || state.isUncertain || state.initialInput != state.input) detail.open(original.id)
        }
    }

    fun showSaved(event: EventBo, onNavigate: (WorkspaceDestinationEnum) -> Unit) {
        events.refreshAfterMutation()
        editor.close()
        detail.open(event.id, saved = true)
        onNavigate(WorkspaceDestinationEnum.EVENTS)
    }

    fun consumeDetailRefresh() {
        if (detail.uiState.value.listRefreshRequired) {
            events.refreshAfterMutation()
            detail.consumeListRefresh()
        }
    }
}
