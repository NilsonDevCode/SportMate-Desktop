package com.sportmate.desktop.ui

import androidx.lifecycle.viewModelScope
import com.sportmate.desktop.data.repository.InMemoryThemePreferenceRepository
import com.sportmate.desktop.domain.usecase.ObserveThemePreferenceUseCase
import com.sportmate.desktop.domain.usecase.SetThemePreferenceUseCase
import com.sportmate.desktop.ui.setting.SettingsViewModel
import com.sportmate.desktop.domain.model.ThemePreferenceEnum
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.cancel
import kotlinx.coroutines.flow.collect
import kotlinx.coroutines.launch
import kotlinx.coroutines.test.StandardTestDispatcher
import kotlinx.coroutines.test.resetMain
import kotlinx.coroutines.test.runCurrent
import kotlinx.coroutines.test.runTest
import kotlinx.coroutines.test.setMain
import kotlin.test.Test
import kotlin.test.assertEquals

@OptIn(ExperimentalCoroutinesApi::class)
class AppViewModelTest {
    @Test
    fun publishesThemeChangesToUiState() = runTest {
        Dispatchers.setMain(StandardTestDispatcher(testScheduler))
        val repository = InMemoryThemePreferenceRepository()
        val observe = ObserveThemePreferenceUseCase(repository)
        val viewModel = AppViewModel(observe)
        val settings = SettingsViewModel(observe, SetThemePreferenceUseCase(repository))
        try {
            val collection = backgroundScope.launch { viewModel.uiState.collect() }
            runCurrent()
            assertEquals(ThemePreferenceEnum.DARK, viewModel.uiState.value.themePreference)
            settings.selectTheme(ThemePreferenceEnum.LIGHT)
            runCurrent()
            assertEquals(ThemePreferenceEnum.LIGHT, viewModel.uiState.value.themePreference)
            collection.cancel()
        } finally {
            settings.viewModelScope.cancel()
            viewModel.viewModelScope.cancel()
            runCurrent()
            Dispatchers.resetMain()
        }
    }
}
