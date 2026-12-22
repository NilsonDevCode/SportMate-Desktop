package com.sportmate.desktop.ui.eventdetail

import com.sportmate.desktop.core.constant.PageConstant
import com.sportmate.desktop.domain.model.EventBo
import com.sportmate.desktop.domain.model.EventStatusEnum
import com.sportmate.desktop.domain.model.MunicipalContextBo
import com.sportmate.desktop.domain.model.NetworkFailureEnum
import com.sportmate.desktop.domain.model.NetworkResult
import com.sportmate.desktop.domain.model.ParticipantPageBo

internal data class EventDetailUiState(
    val context: MunicipalContextBo,
    val eventId: String? = null,
    val event: EventBo? = null,
    val participants: ParticipantPageBo? = null,
    val requestedPage: Int = PageConstant.FIRST_PAGE,
    val isLoading: Boolean = false,
    val isParticipantsLoading: Boolean = false,
    val failure: NetworkResult.Failure? = null,
    val participantsFailure: NetworkResult.Failure? = null,
    val isCancelDialogOpen: Boolean = false,
    val cancellationReason: String = "",
    val isCancellationReasonInvalid: Boolean = false,
    val isCancelling: Boolean = false,
    val cancellationFailure: NetworkResult.Failure? = null,
    val isCancellationUncertain: Boolean = false,
    val listRefreshRequired: Boolean = false,
    val wasSaved: Boolean = false,
    val wasCancelled: Boolean = false,
) {
    val isSessionInvalid: Boolean get() = listOf(failure, participantsFailure, cancellationFailure)
        .any { it?.kind == NetworkFailureEnum.UNAUTHENTICATED }
    val canManage: Boolean get() = event?.status == EventStatusEnum.PUBLISHED && !isLoading &&
        !isCancelling && failure == null && !isSessionInvalid && !isCancellationUncertain
    val hasPreviousPage: Boolean get() = !isParticipantsLoading && participants?.page?.let { it > PageConstant.FIRST_PAGE } == true
    val hasNextPage: Boolean get() = !isParticipantsLoading && participants?.let { it.page.inc() < it.totalPages } == true
}
