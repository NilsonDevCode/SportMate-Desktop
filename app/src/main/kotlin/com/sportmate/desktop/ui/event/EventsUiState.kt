package com.sportmate.desktop.ui.event

import com.sportmate.desktop.core.constant.PageConstant
import com.sportmate.desktop.domain.model.EventBo
import com.sportmate.desktop.domain.model.EventFilterBo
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
    val statusFilter: EventStatusEnum? = null,
    val page: EventPageBo? = null,
    val requestedPage: Int = PageConstant.FIRST_PAGE,
    val sports: List<SportBo> = emptyList(),
    val isLoading: Boolean = true,
    val isSportsLoading: Boolean = true,
    val failure: NetworkResult.Failure? = null,
    val sportsFailure: NetworkResult.Failure? = null,
    val requiresCreationReconciliation: Boolean = false,
) {
    val canChooseLocality: Boolean
        get() = context.managementScope == MunicipalManagementScopeEnum.MUNICIPALITY

    val normalizedDraft: EventFilterBo
        get() = draftFilter.copy(text = draftFilter.text?.trim()?.takeIf { it.isNotEmpty() })

    val hasPendingFilters: Boolean
        get() = normalizedDraft != appliedFilter

    val isSessionInvalid: Boolean
        get() = failure?.kind == NetworkFailureEnum.UNAUTHENTICATED ||
            sportsFailure?.kind == NetworkFailureEnum.UNAUTHENTICATED

    val visibleEvents: List<EventBo>
        get() = if (isSessionInvalid) emptyList() else page?.events.orEmpty().filter {
            statusFilter == null || it.status == statusFilter
        }

    val hasPreviousPage: Boolean
        get() = !isLoading && !hasPendingFilters && !isSessionInvalid &&
            page?.let { it.page > PageConstant.FIRST_PAGE } == true

    val hasNextPage: Boolean
        get() = !isLoading && !hasPendingFilters && !isSessionInvalid &&
            page?.let { it.page.inc() < it.totalPages } == true
}
