package com.sportmate.desktop.ui

import androidx.lifecycle.viewModelScope
import com.sportmate.desktop.di.AppContainer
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
        val viewModel = AppContainer().createAppViewModel()
        try {
            val collection = backgroundScope.launch { viewModel.uiState.collect() }
            runCurrent()
            assertEquals(ThemePreferenceEnum.DARK, viewModel.uiState.value.themePreference)
            viewModel.onThemePreferenceChange(ThemePreferenceEnum.LIGHT)
            runCurrent()
            assertEquals(ThemePreferenceEnum.LIGHT, viewModel.uiState.value.themePreference)
            collection.cancel()
        } finally {
            viewModel.viewModelScope.cancel()
            runCurrent()
            Dispatchers.resetMain()
        }
    }
}
