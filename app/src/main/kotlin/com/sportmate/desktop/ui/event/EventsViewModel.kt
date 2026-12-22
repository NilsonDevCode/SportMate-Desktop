package com.sportmate.desktop.ui.event

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.sportmate.desktop.core.constant.EventQueryConstant
import com.sportmate.desktop.core.constant.PageConstant
import com.sportmate.desktop.domain.model.EventBo
import com.sportmate.desktop.domain.model.EventFilterBo
import com.sportmate.desktop.domain.model.EventPageBo
import com.sportmate.desktop.domain.model.MunicipalContextBo
import com.sportmate.desktop.domain.model.MunicipalEventScope
import com.sportmate.desktop.domain.model.MunicipalManagementScopeEnum
import com.sportmate.desktop.domain.model.NetworkFailureEnum
import com.sportmate.desktop.domain.model.NetworkResult
import com.sportmate.desktop.domain.model.PageRequestBo
import com.sportmate.desktop.domain.usecase.GetEventsUseCase
import com.sportmate.desktop.domain.usecase.GetSportsUseCase
import kotlinx.coroutines.Job
import kotlinx.coroutines.ensureActive
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

internal class EventsViewModel(
    private val context: MunicipalContextBo,
    private val getEvents: GetEventsUseCase,
    private val getSports: GetSportsUseCase,
) : ViewModel() {
    private val initialFilter = EventFilterBo(
        municipalityId = context.municipalityId,
        localityId = context.assignedLocalityId.takeIf {
            context.managementScope == MunicipalManagementScopeEnum.LOCALITY
        },
    )

    val uiState: StateFlow<EventsUiState>
        field = MutableStateFlow(EventsUiState(context = context, draftFilter = initialFilter))

    private var pageJob: Job? = null
    private var sportsJob: Job? = null

    init {
        loadSports()
        loadPage(initialFilter, PageConstant.FIRST_PAGE)
    }

    fun onAction(action: EventsAction) {
        if (uiState.value.isSessionInvalid) return
        when (action) {
            is EventsAction.SearchChanged -> updateSearch(action.text)
            is EventsAction.SportChanged -> updateSport(action.sportId)
            is EventsAction.LocalityChanged -> updateLocality(action.localityId)
            is EventsAction.StatusChanged -> uiState.value = uiState.value.copy(statusFilter = action.status)
            EventsAction.ApplyFilters -> applyFilters()
            EventsAction.ResetFilters -> resetFilters()
            EventsAction.Refresh -> refresh()
            EventsAction.RetrySports -> if (!uiState.value.isSportsLoading) loadSports()
            EventsAction.PreviousPage -> movePage(forward = false)
            EventsAction.NextPage -> movePage(forward = true)
            EventsAction.AcknowledgeUncertainCreation -> acknowledgeUncertainCreation()
        }
    }

    fun refreshAfterMutation() {
        val state = uiState.value
        if (!state.isSessionInvalid) loadPage(state.appliedFilter, state.requestedPage)
    }

    fun markUncertainCreation() {
        uiState.value = uiState.value.copy(requiresCreationReconciliation = true)
        refreshAfterMutation()
    }

    private fun acknowledgeUncertainCreation() {
        val state = uiState.value
        if (!state.isLoading && state.failure == null && state.page != null) {
            uiState.value = state.copy(requiresCreationReconciliation = false)
        }
    }

    private fun updateSearch(text: String) {
        updateDraft { it.copy(text = text.take(EventQueryConstant.MAX_SEARCH_LENGTH)) }
    }

    private fun updateSport(sportId: Long?) {
        if (sportId == null || uiState.value.sports.any { it.id == sportId }) {
            updateDraft { it.copy(sportId = sportId) }
        }
    }

    private fun updateLocality(localityId: Long?) {
        if (!uiState.value.canChooseLocality) return
        if (localityId == null || context.localities.any { it.id == localityId }) {
            updateDraft { it.copy(localityId = localityId) }
        }
    }

    private fun updateDraft(transform: (EventFilterBo) -> EventFilterBo) {
        val state = uiState.value
        uiState.value = state.copy(draftFilter = transform(state.draftFilter))
    }

    private fun applyFilters() {
        val state = uiState.value
        if (state.hasPendingFilters) loadPage(state.normalizedDraft, PageConstant.FIRST_PAGE)
    }

    private fun resetFilters() {
        uiState.value = uiState.value.copy(draftFilter = initialFilter, statusFilter = null)
        loadPage(initialFilter, PageConstant.FIRST_PAGE)
    }

    private fun refresh() {
        val state = uiState.value
        if (!state.isLoading) loadPage(state.appliedFilter, state.requestedPage)
    }

    private fun movePage(forward: Boolean) {
        val state = uiState.value
        val page = state.page ?: return
        if (forward && state.hasNextPage) loadPage(state.appliedFilter, page.page.inc())
        if (!forward && state.hasPreviousPage) loadPage(state.appliedFilter, page.page.dec())
    }

    private fun loadSports() {
        sportsJob?.cancel()
        uiState.value = uiState.value.copy(isSportsLoading = true, sportsFailure = null)
        sportsJob = viewModelScope.launch {
            val result = getSports()
            ensureActive()
            uiState.value = when (result) {
                is NetworkResult.Success -> uiState.value.copy(
                    sports = result.value.sortedBy { it.name }, isSportsLoading = false,
                )
                is NetworkResult.Failure -> uiState.value.copy(isSportsLoading = false, sportsFailure = result)
            }
        }
    }

    private fun loadPage(filter: EventFilterBo, requestedPage: Int) {
        pageJob?.cancel()
        uiState.value = uiState.value.copy(
            appliedFilter = filter, requestedPage = requestedPage,
            page = null, isLoading = true, failure = null,
        )
        if (!uiState.value.canChooseLocality && initialFilter.localityId == null) {
            acceptPage(NetworkResult.Failure(NetworkFailureEnum.INVALID_RESPONSE), filter, requestedPage)
            return
        }
        pageJob = viewModelScope.launch {
            val result = getEvents(filter, PageRequestBo(page = requestedPage))
            ensureActive()
            acceptPage(result, filter, requestedPage)
        }
    }

    private fun acceptPage(result: NetworkResult<EventPageBo>, filter: EventFilterBo, requestedPage: Int) {
        uiState.value = when (result) {
            is NetworkResult.Success -> if (isAllowedPage(result.value, filter, requestedPage)) {
                uiState.value.copy(page = result.value, isLoading = false)
            } else {
                uiState.value.copy(isLoading = false, failure = NetworkResult.Failure(NetworkFailureEnum.INVALID_RESPONSE))
            }
            is NetworkResult.Failure -> uiState.value.copy(isLoading = false, failure = result)
        }
    }

    private fun isAllowedPage(page: EventPageBo, filter: EventFilterBo, requestedPage: Int): Boolean =
        page.page == requestedPage && page.totalPages >= PageConstant.FIRST_PAGE &&
            page.totalElements >= page.events.size.toLong() &&
            page.events.all { isAllowedEvent(it, filter) }

    private fun isAllowedEvent(event: EventBo, filter: EventFilterBo): Boolean =
        MunicipalEventScope.allowsEvent(context, event) &&
            (filter.localityId == null || event.localityId == filter.localityId) &&
            (filter.sportId == null || event.sportId == filter.sportId)
}
