package com.sportmate.desktop.ui

import com.sportmate.desktop.domain.model.ThemePreferenceEnum
import kotlin.test.Test
import kotlin.test.assertFalse
import kotlin.test.assertTrue

class AppUiStateTest {
    @Test
    fun defaultsToDark() {
        assertTrue(AppUiState().isDarkTheme)
    }

    @Test
    fun lightThemeIsExplicit() {
        assertFalse(AppUiState(ThemePreferenceEnum.LIGHT).isDarkTheme)
    }

    @Test
    fun darkThemeIsExplicit() {
        assertTrue(AppUiState(ThemePreferenceEnum.DARK).isDarkTheme)
    }
}
