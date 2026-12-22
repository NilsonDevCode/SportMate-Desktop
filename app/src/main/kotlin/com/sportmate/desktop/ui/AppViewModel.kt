package com.sportmate.desktop.ui

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.sportmate.desktop.core.constant.StateFlowConstant
import com.sportmate.desktop.domain.model.ThemePreferenceEnum
import com.sportmate.desktop.domain.usecase.ObserveThemePreferenceUseCase
import com.sportmate.desktop.domain.usecase.SetThemePreferenceUseCase
import com.sportmate.desktop.ui.navigation.WorkspaceDestinationEnum
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

internal class AppViewModel(
    observeThemePreference: ObserveThemePreferenceUseCase,
    private val setThemePreference: SetThemePreferenceUseCase,
) : ViewModel() {
    private val themePreference = observeThemePreference()

    private val destination = MutableStateFlow(WorkspaceDestinationEnum.DASHBOARD)

    val uiState: StateFlow<AppUiState> = combine(themePreference, destination) { preference, route ->
        AppUiState(destination = route, themePreference = preference)
    }
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(StateFlowConstant.STOP_TIMEOUT_MILLIS),
            initialValue = AppUiState(themePreference = themePreference.value),
        )

    fun onNavigate(destination: WorkspaceDestinationEnum) {
        this.destination.value = destination
    }

    fun onThemePreferenceChange(preference: ThemePreferenceEnum) {
        viewModelScope.launch {
            setThemePreference(preference)
        }
    }
}
