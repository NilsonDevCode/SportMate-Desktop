package com.sportmate.desktop.ui.event

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.sportmate.desktop.core.constant.EventFormConstant
import com.sportmate.desktop.core.constant.EventHistoryConstant
import com.sportmate.desktop.core.constant.EventQueryConstant
import com.sportmate.desktop.core.constant.PageConstant
import com.sportmate.desktop.domain.model.EventBo
import com.sportmate.desktop.domain.model.EventFilterBo
import com.sportmate.desktop.domain.model.EventHistoryDateFilterBo
import com.sportmate.desktop.domain.model.EventHistoryDeletionBo
import com.sportmate.desktop.domain.model.EventHistoryPolicy
import com.sportmate.desktop.domain.model.EventPageBo
import com.sportmate.desktop.domain.model.EventStatusEnum
import com.sportmate.desktop.domain.model.MunicipalContextBo
import com.sportmate.desktop.domain.model.MunicipalEventScope
import com.sportmate.desktop.domain.model.MunicipalManagementScopeEnum
import com.sportmate.desktop.domain.model.NetworkFailureEnum
import com.sportmate.desktop.domain.model.NetworkResult
import com.sportmate.desktop.domain.model.PageRequestBo
import com.sportmate.desktop.domain.usecase.DeleteEventHistoryUseCase
import com.sportmate.desktop.domain.usecase.GetEventHistoryUseCase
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
    private val getHistory: GetEventHistoryUseCase,
    private val deleteHistory: DeleteEventHistoryUseCase,
) : ViewModel() {
    private val initialFilter = EventFilterBo(
        municipalityId = context.municipalityId,
        status = EventStatusEnum.PUBLISHED,
        descending = false,
        localityId = context.assignedLocalityId.takeIf {
            context.managementScope == MunicipalManagementScopeEnum.LOCALITY
        },
    )

    private val initialHistoryFilter = initialFilter.copy(status = EventStatusEnum.COMPLETED, descending = true)

    val uiState: StateFlow<EventsUiState>
        field = MutableStateFlow(EventsUiState(context = context, draftFilter = initialFilter))

    private var pageJob: Job? = null
    private var sportsJob: Job? = null
    private var historyMutationJob: Job? = null

    init {
        loadSports()
        loadPage(initialFilter, PageConstant.FIRST_PAGE)
    }

    fun setHistoryMode(history: Boolean) {
        val state = uiState.value
        if (state.isSessionInvalid || state.isDeletingHistory || state.isHistory == history) return
        val filter = if (history) initialHistoryFilter else initialFilter
        uiState.value = state.copy(
            draftFilter = filter, historyDates = EventHistoryDateFilterBo(),
            historyDeletionFailure = null, historyDeletionSucceeded = false,
            selectedHistoryIds = emptySet(), pendingHistoryDeletion = null,
        )
        loadPage(filter, PageConstant.FIRST_PAGE)
    }

    fun onAction(action: EventsAction) {
        val state = uiState.value
        if (state.isSessionInvalid || state.isDeletingHistory) return
        if (state.pendingHistoryDeletion != null && action != EventsAction.ConfirmHistoryDeletion &&
            action != EventsAction.DismissHistoryDeletion) return
        when (action) {
            is EventsAction.SearchChanged -> updateSearch(action.text)
            is EventsAction.SportChanged -> updateSport(action.sportId)
            is EventsAction.LocalityChanged -> updateLocality(action.localityId)
            is EventsAction.StatusChanged -> changeStatus(action.status)
            EventsAction.ApplyFilters -> applyFilters()
            EventsAction.ResetFilters -> resetFilters()
            EventsAction.Refresh -> refresh()
            EventsAction.RetrySports -> if (!uiState.value.isSportsLoading) loadSports()
            EventsAction.PreviousPage -> movePage(forward = false)
            EventsAction.NextPage -> movePage(forward = true)
            is EventsAction.HistoryFromChanged -> updateHistoryDates { it.copy(fromDate = action.text.take(EventHistoryConstant.MAX_DATE_LENGTH)) }
            is EventsAction.HistoryToChanged -> updateHistoryDates { it.copy(toDate = action.text.take(EventHistoryConstant.MAX_DATE_LENGTH)) }
            is EventsAction.HistoryZoneChanged -> if (action.zone.id in setOf(EventFormConstant.MAINLAND_ZONE_ID,
                EventFormConstant.CANARY_ZONE_ID, EventFormConstant.CEUTA_ZONE_ID)) updateHistoryDates { it.copy(zone = action.zone) }
            is EventsAction.ToggleHistorySelection -> toggleHistorySelection(action.eventId)
            is EventsAction.RequestHistoryDelete -> requestHistoryDeletion(EventHistoryDeletionBo.Single(action.eventId))
            is EventsAction.RequestHistoryClear -> requestHistoryDeletion(EventHistoryDeletionBo.Clear(action.scope))
            EventsAction.RequestSelectedHistoryDeletion -> requestHistoryDeletion(EventHistoryDeletionBo.Selection(state.selectedHistoryIds))
            EventsAction.ConfirmHistoryDeletion -> confirmHistoryDeletion()
            EventsAction.DismissHistoryDeletion -> uiState.value = state.copy(pendingHistoryDeletion = null)
            EventsAction.AcknowledgeUncertainCreation -> acknowledgeUncertainCreation()
        }
    }

    fun refreshAfterMutation() {
        val state = uiState.value
        if (!state.isSessionInvalid && !state.isDeletingHistory) loadPage(state.appliedFilter, PageConstant.FIRST_PAGE)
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

    private fun changeStatus(status: EventStatusEnum?) {
        val state = uiState.value
        val allowed = if (state.isHistory) EventHistoryPolicy.isHistorical(status)
            else status == EventStatusEnum.PUBLISHED || status == EventStatusEnum.IN_PROGRESS
        if (!allowed) return
        if (state.draftFilter.status == status && state.appliedFilter.status == status) return
        uiState.value = state.copy(draftFilter = state.draftFilter.copy(status = status),
            historyDeletionFailure = null, historyDeletionSucceeded = false)
        loadPage(state.appliedFilter.copy(status = status), PageConstant.FIRST_PAGE)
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
        uiState.value = state.copy(draftFilter = transform(state.draftFilter), selectedHistoryIds = emptySet())
    }

    private fun applyFilters() {
        val state = uiState.value
        if (state.hasPendingFilters && state.isHistoryDateRangeValid) loadPage(state.normalizedDraft, PageConstant.FIRST_PAGE)
    }

    private fun resetFilters() {
        val state = uiState.value
        val filter = if (state.isHistory) initialHistoryFilter else initialFilter
        uiState.value = state.copy(draftFilter = filter, historyDates = EventHistoryDateFilterBo(),
            historyDeletionFailure = null, historyDeletionSucceeded = false)
        loadPage(filter, PageConstant.FIRST_PAGE)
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

    private fun updateHistoryDates(transform: (EventHistoryDateFilterBo) -> EventHistoryDateFilterBo) {
        val state = uiState.value
        if (state.isHistory) uiState.value = state.copy(historyDates = transform(state.historyDates),
            selectedHistoryIds = emptySet())
    }

    private fun toggleHistorySelection(eventId: String) {
        val state = uiState.value
        if (!state.canDeleteHistory || state.visibleEvents.none { it.id == eventId }) return
        val ids = state.selectedHistoryIds
        val next = if (eventId in ids) ids - eventId else {
            if (ids.size >= EventHistoryConstant.MAX_BULK_SIZE) return
            ids + eventId
        }
        uiState.value = state.copy(selectedHistoryIds = next)
    }

    private fun requestHistoryDeletion(deletion: EventHistoryDeletionBo) {
        val state = uiState.value
        if (state.canDeleteHistory && EventHistoryPolicy.allowsDeletion(deletion, context, state.visibleEvents)) {
            uiState.value = state.copy(pendingHistoryDeletion = deletion)
        }
    }

    private fun confirmHistoryDeletion() {
        val state = uiState.value
        val deletion = state.pendingHistoryDeletion ?: return
        if (!state.canDeleteHistory || !EventHistoryPolicy.allowsDeletion(deletion, context, state.visibleEvents)) {
            uiState.value = state.copy(pendingHistoryDeletion = null)
            return
        }
        uiState.value = state.copy(isDeletingHistory = true, pendingHistoryDeletion = null,
            historyDeletionFailure = null, historyDeletionSucceeded = false)
        historyMutationJob = viewModelScope.launch {
            val result = deleteHistory(deletion, context, state.visibleEvents)
            ensureActive()
            val current = uiState.value
            uiState.value = current.copy(
                isDeletingHistory = false, selectedHistoryIds = emptySet(),
                historyDeletionSucceeded = result is NetworkResult.Success,
                historyDeletionFailure = result as? NetworkResult.Failure,
            )
            // Never retry a destructive request automatically. Re-read authoritative history.
            if (!uiState.value.isSessionInvalid) loadPage(current.appliedFilter, PageConstant.FIRST_PAGE)
        }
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
            selectedHistoryIds = emptySet(), pendingHistoryDeletion = null,
        )
        if (!uiState.value.canChooseLocality && initialFilter.localityId == null) {
            acceptPage(NetworkResult.Failure(NetworkFailureEnum.INVALID_RESPONSE), filter, requestedPage)
            return
        }
        pageJob = viewModelScope.launch {
            val page = PageRequestBo(page = requestedPage)
            val result = if (EventHistoryPolicy.isHistorical(filter.status)) getHistory(filter, page)
                else getEvents(filter, page)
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
            (filter.sportId == null || event.sportId == filter.sportId) &&
            event.status == filter.status
}
