package com.sportmate.desktop.ui.dashboard

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.sportmate.desktop.domain.model.MunicipalContextBo
import com.sportmate.desktop.domain.model.NetworkResult
import com.sportmate.desktop.domain.usecase.GetUpcomingMunicipalEventsUseCase
import kotlinx.coroutines.Job
import kotlinx.coroutines.ensureActive
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

internal class DashboardViewModel(
    private val context: MunicipalContextBo,
    private val getUpcoming: GetUpcomingMunicipalEventsUseCase,
) : ViewModel() {
    val uiState: StateFlow<DashboardUiState>
        field = MutableStateFlow(DashboardUiState(context))

    private var loadJob: Job? = null

    fun refresh() {
        if (uiState.value.isSessionInvalid) return
        loadJob?.cancel()
        uiState.value = DashboardUiState(context)
        loadJob = viewModelScope.launch {
            val result = getUpcoming(context)
            ensureActive()
            uiState.value = when (result) {
                is NetworkResult.Success -> DashboardUiState(context, upcoming = result.value, isLoading = false)
                is NetworkResult.Failure -> DashboardUiState(context, isLoading = false, failure = result)
            }
        }
    }
}
