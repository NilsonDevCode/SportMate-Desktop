package com.sportmate.desktop.ui.eventeditor

import com.sportmate.desktop.domain.model.EventBo
import com.sportmate.desktop.domain.model.EventDraftIssueEnum
import com.sportmate.desktop.domain.model.EventDraftPolicy
import com.sportmate.desktop.domain.model.EventStatusEnum
import com.sportmate.desktop.domain.model.MunicipalContextBo
import com.sportmate.desktop.domain.model.NetworkFailureEnum
import com.sportmate.desktop.domain.model.NetworkResult

internal data class EventEditorUiState(
    val context: MunicipalContextBo,
    val input: EventEditorInput? = null,
    val initialInput: EventEditorInput? = null,
    val original: EventBo? = null,
    val issues: Set<EventDraftIssueEnum> = emptySet(),
    val failure: NetworkResult.Failure? = null,
    val conflict: Boolean = false,
    val latestVersion: EventBo? = null,
    val conflictFailure: NetworkResult.Failure? = null,
    val isLoadingConflict: Boolean = false,
    val isSaving: Boolean = false,
    val isConfirmingSave: Boolean = false,
    val isUncertain: Boolean = false,
    val savedEvent: EventBo? = null,
) {
    val isOpen: Boolean get() = input != null
    val isDirty: Boolean get() = input != initialInput
    val isBusy: Boolean get() = isSaving || isLoadingConflict
    val isSessionInvalid: Boolean get() = failure?.kind == NetworkFailureEnum.UNAUTHENTICATED ||
        conflictFailure?.kind == NetworkFailureEnum.UNAUTHENTICATED
    val canEdit: Boolean get() = isOpen && !isBusy && !isConfirmingSave && !isUncertain &&
        !conflict && !isSessionInvalid && savedEvent == null
    val canRequestSave: Boolean get() = canEdit && (original == null || isDirty)
    val canUseLatest: Boolean get() = latestVersion?.status == EventStatusEnum.PUBLISHED && !isBusy
    val requiresReason: Boolean get() = original?.let { event ->
        input?.let { EventDraftPolicy.requiresReason(it.toCandidate(), event) }
    } == true
}
