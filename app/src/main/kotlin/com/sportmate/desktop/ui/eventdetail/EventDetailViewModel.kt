package com.sportmate.desktop.ui.eventdetail

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.sportmate.desktop.core.constant.EventFormConstant
import com.sportmate.desktop.core.constant.PageConstant
import com.sportmate.desktop.domain.model.EventBo
import com.sportmate.desktop.domain.model.EventDraftPolicy
import com.sportmate.desktop.domain.model.EventMutationFailurePolicy
import com.sportmate.desktop.domain.model.EventStatusEnum
import com.sportmate.desktop.domain.model.MunicipalContextBo
import com.sportmate.desktop.domain.model.MunicipalEventScope
import com.sportmate.desktop.domain.model.NetworkFailureEnum
import com.sportmate.desktop.domain.model.NetworkResult
import com.sportmate.desktop.domain.model.PageRequestBo
import com.sportmate.desktop.domain.model.RegistrationStatusEnum
import com.sportmate.desktop.domain.model.ParticipantDetailsPageBo
import com.sportmate.desktop.domain.usecase.CancelEventUseCase
import com.sportmate.desktop.domain.usecase.ExpelEventParticipantUseCase
import com.sportmate.desktop.domain.usecase.GetEventDetailUseCase
import com.sportmate.desktop.domain.usecase.GetActiveEventParticipantsUseCase
import kotlinx.coroutines.Job
import kotlinx.coroutines.ensureActive
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

internal class EventDetailViewModel(
    private val context: MunicipalContextBo,
    private val getDetail: GetEventDetailUseCase,
    private val getParticipants: GetActiveEventParticipantsUseCase,
    private val cancelEvent: CancelEventUseCase,
    private val expelParticipant: ExpelEventParticipantUseCase,
) : ViewModel() {
    val uiState: StateFlow<EventDetailUiState>
        field = MutableStateFlow(EventDetailUiState(context))

    private var detailJob: Job? = null
    private var participantJob: Job? = null
    private var mutationJob: Job? = null

    fun open(eventId: String, saved: Boolean = false) {
        if (uiState.value.isMutating) return
        close()
        uiState.value = EventDetailUiState(context, eventId = eventId, wasSaved = saved)
        loadDetail()
    }

    fun close() {
        if (uiState.value.isMutating) return
        detailJob?.cancel()
        participantJob?.cancel()
        mutationJob?.cancel()
        uiState.value = EventDetailUiState(context)
    }

    fun consumeListRefresh() {
        uiState.value = uiState.value.copy(listRefreshRequired = false)
    }

    fun onAction(action: EventDetailAction) {
        val state = uiState.value
        if (state.eventId == null || state.isSessionInvalid || state.isMutating) return
        if (state.expulsionTarget != null && action != EventDetailAction.DismissExpulsion &&
            action != EventDetailAction.ConfirmExpulsion) return
        if (state.isCancelDialogOpen && (action is EventDetailAction.RequestExpulsion ||
            action == EventDetailAction.ConfirmExpulsion)) return
        when (action) {
            EventDetailAction.Refresh -> if (!state.isLoading) loadDetail()
            EventDetailAction.RetryParticipants -> if (!state.isParticipantsLoading) loadParticipants(state.requestedPage)
            EventDetailAction.PreviousPage -> if (state.hasPreviousPage) loadParticipants(requireNotNull(state.participants).page.dec())
            EventDetailAction.NextPage -> if (state.hasNextPage) loadParticipants(requireNotNull(state.participants).page.inc())
            EventDetailAction.RequestCancellation -> if (state.canManage) {
                uiState.value = state.copy(isCancelDialogOpen = true, cancellationReason = "", isCancellationReasonInvalid = false)
            }
            is EventDetailAction.CancellationReasonChanged -> if (state.isCancelDialogOpen) {
                uiState.value = state.copy(cancellationReason = action.value.take(EventFormConstant.MAX_REASON_LENGTH), isCancellationReasonInvalid = false)
            }
            EventDetailAction.DismissCancellation -> uiState.value = state.copy(isCancelDialogOpen = false, cancellationReason = "")
            EventDetailAction.ConfirmCancellation -> confirmCancellation()
            is EventDetailAction.RequestExpulsion -> {
                val participant = state.participants?.items?.firstOrNull { it.registrationId == action.registrationId }
                if (participant != null && state.canExpel(participant)) {
                    uiState.value = state.copy(expulsionTarget = participant, expulsionFailure = null, wasExpelled = false)
                }
            }
            EventDetailAction.DismissExpulsion -> uiState.value = state.copy(expulsionTarget = null)
            EventDetailAction.ConfirmExpulsion -> confirmExpulsion()
        }
    }

    private fun loadDetail() {
        val state = uiState.value
        val eventId = state.eventId ?: return
        detailJob?.cancel()
        participantJob?.cancel()
        uiState.value = state.copy(expulsionTarget = null, isLoading = true, isParticipantsLoading = false, participants = null, failure = null, participantsFailure = null)
        detailJob = viewModelScope.launch {
            val result = getDetail(eventId)
            ensureActive()
            acceptDetail(result, eventId)
        }
    }

    private fun acceptDetail(result: NetworkResult<EventBo>, eventId: String) {
        val state = uiState.value
        when (result) {
            is NetworkResult.Success -> if (isAllowed(result.value, eventId)) {
                val resolvedCancellation = state.isCancellationUncertain && result.value.status == EventStatusEnum.CANCELLED
                uiState.value = state.copy(
                    event = result.value, isLoading = false, isCancellationUncertain = false,
                    wasCancelled = state.wasCancelled || resolvedCancellation,
                    listRefreshRequired = state.listRefreshRequired || resolvedCancellation,
                    cancellationFailure = if (resolvedCancellation) null else state.cancellationFailure,
                )
                loadParticipants(PageConstant.FIRST_PAGE)
            } else denyDetail(NetworkResult.Failure(NetworkFailureEnum.INVALID_RESPONSE))
            is NetworkResult.Failure -> denyDetail(result)
        }
    }

    private fun denyDetail(failure: NetworkResult.Failure) {
        uiState.value = uiState.value.copy(event = null, participants = null, isLoading = false, failure = failure)
    }

    private fun isAllowed(event: EventBo, eventId: String): Boolean =
        event.id == eventId && MunicipalEventScope.allowsEvent(context, event)

    private fun loadParticipants(page: Int) {
        val state = uiState.value
        val event = state.event ?: return
        if (!isAllowed(event, state.eventId.orEmpty()) || state.isLoading) return
        participantJob?.cancel()
        uiState.value = state.copy(expulsionTarget = null, participants = null, requestedPage = page, isParticipantsLoading = true, participantsFailure = null)
        participantJob = viewModelScope.launch {
            val result = getParticipants(event.id, PageRequestBo(page = page))
            ensureActive()
            acceptParticipants(result, page)
        }
    }

    private fun acceptParticipants(result: NetworkResult<ParticipantDetailsPageBo>, requestedPage: Int) {
        val state = uiState.value
        if (result is NetworkResult.Success && result.value.page == requestedPage &&
            result.value.totalPages >= PageConstant.FIRST_PAGE && result.value.items.isEmpty() &&
            requestedPage > PageConstant.FIRST_PAGE && requestedPage >= result.value.totalPages) {
            loadParticipants(PageConstant.FIRST_PAGE)
            return
        }
        uiState.value = when (result) {
            is NetworkResult.Success -> if (result.value.page == requestedPage && result.value.totalPages >= PageConstant.FIRST_PAGE &&
                result.value.totalElements >= result.value.items.size.toLong() &&
                result.value.items.distinctBy { it.registrationId }.size == result.value.items.size &&
                result.value.items.none { it.status == RegistrationStatusEnum.CANCELLED }) {
                state.copy(participants = result.value, isParticipantsLoading = false)
            } else state.copy(isParticipantsLoading = false, participantsFailure = NetworkResult.Failure(NetworkFailureEnum.INVALID_RESPONSE))
            is NetworkResult.Failure -> state.copy(isParticipantsLoading = false, participantsFailure = result)
        }
    }

    private fun confirmExpulsion() {
        val state = uiState.value
        val event = state.event ?: return
        val target = state.expulsionTarget ?: return
        if (!state.canExpel(target) || !isAllowed(event, state.eventId.orEmpty())) {
            uiState.value = state.copy(expulsionTarget = null)
            return
        }
        participantJob?.cancel()
        uiState.value = state.copy(
            expulsionTarget = null, isExpelling = true, expulsionFailure = null,
            wasExpelled = false, participants = null, isParticipantsLoading = false,
        )
        mutationJob = viewModelScope.launch {
            val result = expelParticipant(event.id, target.registrationId)
            ensureActive()
            when (result) {
                is NetworkResult.Success -> {
                    uiState.value = uiState.value.copy(isExpelling = false, wasExpelled = true, listRefreshRequired = true)
                    loadDetail()
                }
                is NetworkResult.Failure -> {
                    uiState.value = uiState.value.copy(isExpelling = false, expulsionFailure = result, listRefreshRequired = true)
                    if (result.kind != NetworkFailureEnum.UNAUTHENTICATED) loadDetail()
                }
            }
        }
    }

    private fun confirmCancellation() {
        val state = uiState.value
        val event = state.event ?: return
        if (!state.canManage || !state.isCancelDialogOpen) return
        if (!EventDraftPolicy.validCancellationReason(state.cancellationReason)) {
            uiState.value = state.copy(isCancellationReasonInvalid = true)
            return
        }
        participantJob?.cancel()
        uiState.value = state.copy(isCancelling = true, isCancelDialogOpen = false, cancellationFailure = null, isParticipantsLoading = false, participants = null, participantsFailure = null)
        mutationJob = viewModelScope.launch {
            val result = cancelEvent(event.id, state.cancellationReason.trim())
            ensureActive()
            acceptCancellation(result, event.id)
        }
    }

    private fun acceptCancellation(result: NetworkResult<EventBo>, eventId: String) {
        when (result) {
            is NetworkResult.Success -> if (isAllowed(result.value, eventId) && result.value.status == EventStatusEnum.CANCELLED) {
                uiState.value = uiState.value.copy(event = result.value, isCancelling = false, wasCancelled = true, listRefreshRequired = true, cancellationReason = "")
                loadParticipants(PageConstant.FIRST_PAGE)
            } else cancellationFailed(NetworkResult.Failure(NetworkFailureEnum.INVALID_RESPONSE))
            is NetworkResult.Failure -> cancellationFailed(result)
        }
    }

    private fun cancellationFailed(failure: NetworkResult.Failure) {
        val uncertain = EventMutationFailurePolicy.isUncertain(failure)
        uiState.value = uiState.value.copy(
            isCancelling = false, cancellationFailure = failure,
            isCancellationUncertain = uncertain, listRefreshRequired = uncertain || failure.kind == NetworkFailureEnum.CONFLICT,
        )
        if (uncertain || failure.kind == NetworkFailureEnum.CONFLICT) loadDetail()
    }
}
