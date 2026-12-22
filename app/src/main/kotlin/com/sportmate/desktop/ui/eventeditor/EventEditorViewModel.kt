package com.sportmate.desktop.ui.eventeditor

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.sportmate.desktop.core.constant.EventFormConstant
import com.sportmate.desktop.domain.model.EventBo
import com.sportmate.desktop.domain.model.EventDraftPolicy
import com.sportmate.desktop.domain.model.EventDraftValidation
import com.sportmate.desktop.domain.model.EventMutationFailurePolicy
import com.sportmate.desktop.domain.model.EventStatusEnum
import com.sportmate.desktop.domain.model.MunicipalContextBo
import com.sportmate.desktop.domain.model.MunicipalEventScope
import com.sportmate.desktop.domain.model.NetworkFailureEnum
import com.sportmate.desktop.domain.model.NetworkResult
import com.sportmate.desktop.domain.model.SportBo
import com.sportmate.desktop.domain.usecase.CreateEventUseCase
import com.sportmate.desktop.domain.usecase.GetEventDetailUseCase
import com.sportmate.desktop.domain.usecase.UpdateEventUseCase
import java.time.Clock
import java.time.ZoneId
import kotlinx.coroutines.Job
import kotlinx.coroutines.ensureActive
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

internal class EventEditorViewModel(
    private val context: MunicipalContextBo,
    private val createEvent: CreateEventUseCase,
    private val updateEvent: UpdateEventUseCase,
    private val getDetail: GetEventDetailUseCase,
    private val clock: Clock = Clock.systemUTC(),
) : ViewModel() {
    val uiState: StateFlow<EventEditorUiState>
        field = MutableStateFlow(EventEditorUiState(context))

    private var job: Job? = null

    fun open(original: EventBo? = null) {
        if (uiState.value.isSaving) return
        job?.cancel()
        if (original != null && (!MunicipalEventScope.allowsEvent(context, original) ||
                original.status != EventStatusEnum.PUBLISHED)) return
        val input = original?.let { EventEditorInput.fromEvent(it) } ?: EventEditorInput.forCreation(context)
        uiState.value = EventEditorUiState(context, input, input, original)
    }

    fun close() {
        if (uiState.value.isSaving) return
        job?.cancel()
        uiState.value = EventEditorUiState(context)
    }

    fun onAction(action: EventEditorAction, sports: List<SportBo>) {
        when (action) {
            EventEditorAction.RequestSave -> requestSave(sports)
            EventEditorAction.ConfirmSave -> confirmSave(sports)
            EventEditorAction.DismissSave -> uiState.value = uiState.value.copy(isConfirmingSave = false)
            EventEditorAction.ReloadConflict -> reloadConflict()
            EventEditorAction.UseLatestVersion -> useLatestVersion()
            else -> changeInput(action)
        }
    }

    private fun changeInput(action: EventEditorAction) {
        val state = uiState.value
        val input = state.input ?: return
        if (!state.canEdit) return
        val changed = when (action) {
            is EventEditorAction.TitleChanged -> input.copy(title = action.value.take(EventFormConstant.MAX_TITLE_LENGTH))
            is EventEditorAction.DescriptionChanged -> input.copy(description = action.value.take(EventFormConstant.MAX_DESCRIPTION_LENGTH))
            is EventEditorAction.MapsChanged -> input.copy(mapsUrl = action.value.take(EventFormConstant.MAX_MAPS_URL_LENGTH))
            is EventEditorAction.CapacityChanged -> input.copy(capacity = action.value.filter(Char::isDigit).take(EventFormConstant.maxCapacityDigits))
            is EventEditorAction.SportChanged -> input.copy(sportId = action.value)
            is EventEditorAction.LocalityChanged -> if (MunicipalEventScope.allowsLocality(context, action.value)) input.copy(localityId = action.value) else input
            is EventEditorAction.DateChanged -> if (action.value == input.date) input else input.copy(date = action.value, offset = null)
            is EventEditorAction.TimeChanged -> if (action.value == input.time) input else input.copy(time = action.value, offset = null)
            is EventEditorAction.ZoneChanged -> if (state.original == null && action.value in supportedZones) input.copy(zone = action.value, offset = null, endOffset = null) else input
            is EventEditorAction.OffsetChanged -> if (action.value in input.validOffsets) input.copy(offset = action.value) else input
            is EventEditorAction.EndDateChanged -> if (action.value == input.endDate) input else input.copy(endDate = action.value, endOffset = null)
            is EventEditorAction.EndTimeChanged -> if (action.value == input.endTime) input else input.copy(endTime = action.value, endOffset = null)
            is EventEditorAction.EndOffsetChanged -> if (action.value in input.validEndOffsets) input.copy(endOffset = action.value) else input
            is EventEditorAction.ReasonChanged -> input.copy(changeReason = action.value.take(EventFormConstant.MAX_REASON_LENGTH))
            else -> input
        }
        uiState.value = state.copy(input = changed, issues = emptySet(), failure = null)
    }

    private fun validate(sports: List<SportBo>): EventDraftValidation? {
        val state = uiState.value
        val input = state.input ?: return null
        return EventDraftPolicy.validate(input.toCandidate(), context, sports, state.original, clock.instant())
    }

    private fun requestSave(sports: List<SportBo>) {
        if (!uiState.value.canRequestSave) return
        when (val result = validate(sports)) {
            is EventDraftValidation.Valid -> uiState.value = uiState.value.copy(isConfirmingSave = true, issues = emptySet(), failure = null)
            is EventDraftValidation.Invalid -> uiState.value = uiState.value.copy(issues = result.issues)
            null -> Unit
        }
    }

    private fun confirmSave(sports: List<SportBo>) {
        val state = uiState.value
        if (!state.isConfirmingSave || state.isBusy || state.isUncertain || state.conflict) return
        when (val result = validate(sports)) {
            is EventDraftValidation.Valid -> save(result, state.original)
            is EventDraftValidation.Invalid -> uiState.value = state.copy(isConfirmingSave = false, issues = result.issues)
            null -> Unit
        }
    }

    private fun save(valid: EventDraftValidation.Valid, original: EventBo?) {
        uiState.value = uiState.value.copy(isSaving = true, isConfirmingSave = false, failure = null)
        job = viewModelScope.launch {
            val result = if (original == null) createEvent(valid.draft)
            else updateEvent(original.id, original.revision, valid.draft)
            ensureActive()
            acceptSave(result, original)
        }
    }

    private suspend fun acceptSave(result: NetworkResult<EventBo>, original: EventBo?) {
        when (result) {
            is NetworkResult.Success -> {
                val event = result.value
                val validResponse = MunicipalEventScope.allowsEvent(context, event) &&
                    event.status == EventStatusEnum.PUBLISHED &&
                    (original == null || event.id == original.id)
                if (validResponse) uiState.value = uiState.value.copy(isSaving = false, savedEvent = event)
                else markFailure(NetworkResult.Failure(NetworkFailureEnum.INVALID_RESPONSE))
            }
            is NetworkResult.Failure -> {
                if (result.kind == NetworkFailureEnum.CONFLICT && original != null) {
                    uiState.value = uiState.value.copy(isSaving = false, conflict = true, failure = result)
                    fetchLatest(original.id)
                } else markFailure(result)
            }
        }
    }

    private fun markFailure(failure: NetworkResult.Failure) {
        uiState.value = uiState.value.copy(
            isSaving = false,
            failure = failure,
            isUncertain = EventMutationFailurePolicy.isUncertain(failure),
        )
    }

    private fun reloadConflict() {
        val state = uiState.value
        val original = state.original ?: return
        if (!state.conflict || state.isBusy || state.isSessionInvalid) return
        uiState.value = state.copy(isLoadingConflict = true, conflictFailure = null)
        job = viewModelScope.launch { fetchLatest(original.id) }
    }

    private suspend fun fetchLatest(eventId: String) {
        uiState.value = uiState.value.copy(isLoadingConflict = true, conflictFailure = null, latestVersion = null)
        val result = getDetail(eventId)
        kotlinx.coroutines.currentCoroutineContext().ensureActive()
        uiState.value = when (result) {
            is NetworkResult.Success -> if (result.value.id == eventId && MunicipalEventScope.allowsEvent(context, result.value)) {
                uiState.value.copy(isLoadingConflict = false, latestVersion = result.value)
            } else uiState.value.copy(isLoadingConflict = false, conflictFailure = NetworkResult.Failure(NetworkFailureEnum.INVALID_RESPONSE))
            is NetworkResult.Failure -> uiState.value.copy(isLoadingConflict = false, conflictFailure = result)
        }
    }

    private fun useLatestVersion() {
        val state = uiState.value
        if (!state.canUseLatest) return
        open(state.latestVersion)
    }

    companion object {
        val supportedZones: List<ZoneId> = listOf(
            ZoneId.of(EventFormConstant.MAINLAND_ZONE_ID),
            ZoneId.of(EventFormConstant.CANARY_ZONE_ID),
            ZoneId.of(EventFormConstant.CEUTA_ZONE_ID),
        )
    }
}
