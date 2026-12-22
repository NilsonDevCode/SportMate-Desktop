package com.sportmate.desktop.ui.event

import com.sportmate.desktop.core.constant.PageConstant
import com.sportmate.desktop.domain.model.EventBo
import com.sportmate.desktop.domain.model.EventFilterBo
import com.sportmate.desktop.domain.model.EventHistoryDateFilterBo
import com.sportmate.desktop.domain.model.EventHistoryDeletionBo
import com.sportmate.desktop.domain.model.EventHistoryPolicy
import com.sportmate.desktop.domain.model.EventPageBo
import com.sportmate.desktop.domain.model.EventStatusEnum
import com.sportmate.desktop.domain.model.MunicipalContextBo
import com.sportmate.desktop.domain.model.MunicipalManagementScopeEnum
import com.sportmate.desktop.domain.model.NetworkFailureEnum
import com.sportmate.desktop.domain.model.NetworkResult
import com.sportmate.desktop.domain.model.SportBo

internal data class EventsUiState(
    val context: MunicipalContextBo,
    val draftFilter: EventFilterBo,
    val appliedFilter: EventFilterBo = draftFilter,
    val page: EventPageBo? = null,
    val requestedPage: Int = PageConstant.FIRST_PAGE,
    val sports: List<SportBo> = emptyList(),
    val isLoading: Boolean = true,
    val isSportsLoading: Boolean = true,
    val failure: NetworkResult.Failure? = null,
    val sportsFailure: NetworkResult.Failure? = null,
    val requiresCreationReconciliation: Boolean = false,
    val historyDates: EventHistoryDateFilterBo = EventHistoryDateFilterBo(),
    val selectedHistoryIds: Set<String> = emptySet(),
    val pendingHistoryDeletion: EventHistoryDeletionBo? = null,
    val isDeletingHistory: Boolean = false,
    val historyDeletionFailure: NetworkResult.Failure? = null,
    val historyDeletionSucceeded: Boolean = false,
) {
    val statusFilter: EventStatusEnum
        get() = draftFilter.status ?: EventStatusEnum.PUBLISHED

    val isHistory: Boolean
        get() = EventHistoryPolicy.isHistorical(appliedFilter.status)

    val canChooseLocality: Boolean
        get() = context.managementScope == MunicipalManagementScopeEnum.MUNICIPALITY

    private val normalizedTextDraft: EventFilterBo
        get() = draftFilter.copy(text = draftFilter.text?.trim()?.takeIf { it.isNotEmpty() })

    val isHistoryDateRangeValid: Boolean
        get() = !isHistory || historyDates.applyTo(normalizedTextDraft) != null

    val normalizedDraft: EventFilterBo
        get() = if (isHistory) historyDates.applyTo(normalizedTextDraft) ?: normalizedTextDraft else normalizedTextDraft

    val hasPendingFilters: Boolean
        get() = !isHistoryDateRangeValid || normalizedDraft != appliedFilter

    val canDeleteHistory: Boolean
        get() = isHistory && !isLoading && !isDeletingHistory && !isSessionInvalid &&
            !hasPendingFilters && failure == null && page != null

    val isSessionInvalid: Boolean
        get() = failure?.kind == NetworkFailureEnum.UNAUTHENTICATED ||
            sportsFailure?.kind == NetworkFailureEnum.UNAUTHENTICATED ||
            historyDeletionFailure?.kind == NetworkFailureEnum.UNAUTHENTICATED

    val visibleEvents: List<EventBo>
        get() = if (isSessionInvalid) emptyList() else page?.events.orEmpty()

    val hasPreviousPage: Boolean
        get() = !isLoading && !isDeletingHistory && !hasPendingFilters && !isSessionInvalid &&
            page?.let { it.page > PageConstant.FIRST_PAGE } == true

    val hasNextPage: Boolean
        get() = !isLoading && !isDeletingHistory && !hasPendingFilters && !isSessionInvalid &&
            page?.let { it.page.inc() < it.totalPages } == true
}
