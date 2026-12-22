package com.sportmate.desktop.ui.setting

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.sportmate.desktop.core.constant.StateFlowConstant
import com.sportmate.desktop.domain.model.ThemePreferenceEnum
import com.sportmate.desktop.domain.usecase.ObserveThemePreferenceUseCase
import com.sportmate.desktop.domain.usecase.SetThemePreferenceUseCase
import java.io.IOException
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

internal class SettingsViewModel(
    observeThemePreference: ObserveThemePreferenceUseCase,
    private val setThemePreference: SetThemePreferenceUseCase,
) : ViewModel() {
    private val preference = observeThemePreference()
    private val operation = MutableStateFlow(SettingsUiState())
    val uiState: StateFlow<SettingsUiState> = combine(preference, operation) { theme, state ->
        state.copy(themePreference = theme)
    }.stateIn(
        viewModelScope,
        SharingStarted.WhileSubscribed(StateFlowConstant.STOP_TIMEOUT_MILLIS),
        SettingsUiState(themePreference = preference.value),
    )

    fun selectTheme(theme: ThemePreferenceEnum) {
        if (operation.value.isSaving) return
        operation.value = SettingsUiState(isSaving = true)
        viewModelScope.launch {
            try {
                setThemePreference(theme)
                operation.value = SettingsUiState()
            } catch (_: IOException) {
                operation.value = SettingsUiState(saveFailed = true)
            } catch (_: SecurityException) {
                operation.value = SettingsUiState(saveFailed = true)
            } finally {
                if (operation.value.isSaving) operation.value = SettingsUiState()
            }
        }
    }
}
