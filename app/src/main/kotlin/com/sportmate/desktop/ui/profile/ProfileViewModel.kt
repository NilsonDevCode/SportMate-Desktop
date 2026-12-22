package com.sportmate.desktop.ui.profile

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.sportmate.desktop.domain.model.NetworkResult
import com.sportmate.desktop.domain.usecase.ChangeAccountPasswordUseCase
import com.sportmate.desktop.domain.usecase.GetMunicipalProfileUseCase
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

internal class ProfileViewModel(
    private val getProfile: GetMunicipalProfileUseCase,
    private val changePassword: ChangeAccountPasswordUseCase,
) : ViewModel() {
    val uiState: StateFlow<ProfileUiState>
        field = MutableStateFlow(ProfileUiState())

    fun refresh() {
        val state = uiState.value
        if (state.isLoading || state.isSaving || state.isSessionInvalid) return
        uiState.value = ProfileUiState(isLoading = true)
        viewModelScope.launch {
            uiState.value = when (val result = getProfile()) {
                is NetworkResult.Success -> ProfileUiState(profile = result.value)
                is NetworkResult.Failure -> ProfileUiState(loadFailure = result.kind)
            }
        }
    }

    fun submitPassword(current: String, password: String, confirmation: String) {
        val state = uiState.value
        if (state.profile == null || state.isSaving || state.isLoading || state.isSessionInvalid) return
        uiState.value = state.copy(isSaving = true, passwordFailure = null)
        viewModelScope.launch {
            uiState.value = when (val result = changePassword(current, password, confirmation)) {
                is NetworkResult.Success -> ProfileUiState(passwordChanged = true)
                is NetworkResult.Failure -> state.copy(isSaving = false, passwordFailure = result.kind)
            }
        }
    }
}
