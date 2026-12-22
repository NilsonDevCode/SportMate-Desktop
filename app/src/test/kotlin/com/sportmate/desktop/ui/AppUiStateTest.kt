package com.sportmate.desktop.ui

import com.sportmate.desktop.domain.model.ThemePreferenceEnum
import kotlin.test.Test
import kotlin.test.assertFalse
import kotlin.test.assertTrue

class AppUiStateTest {
    @Test
    fun defaultsToDarkRegardlessOfSystemAppearance() {
        assertTrue(AppUiState().isDarkTheme(systemDarkTheme = false))
        assertTrue(AppUiState().isDarkTheme(systemDarkTheme = true))
    }

    @Test
    fun systemThemeFollowsSystemAppearance() {
        val uiState = AppUiState(ThemePreferenceEnum.SYSTEM)
        assertTrue(uiState.isDarkTheme(systemDarkTheme = true))
        assertFalse(uiState.isDarkTheme(systemDarkTheme = false))
    }

    @Test
    fun lightThemeOverridesDarkSystemAppearance() {
        val uiState = AppUiState(ThemePreferenceEnum.LIGHT)
        assertFalse(uiState.isDarkTheme(systemDarkTheme = true))
    }

    @Test
    fun darkThemeOverridesLightSystemAppearance() {
        val uiState = AppUiState(ThemePreferenceEnum.DARK)
        assertTrue(uiState.isDarkTheme(systemDarkTheme = false))
    }
}
