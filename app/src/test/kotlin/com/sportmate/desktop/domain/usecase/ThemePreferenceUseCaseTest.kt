package com.sportmate.desktop.domain.usecase

import com.sportmate.desktop.data.repository.InMemoryThemePreferenceRepository
import com.sportmate.desktop.domain.model.ThemePreferenceEnum
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.test.runTest
import kotlin.test.Test
import kotlin.test.assertEquals

@OptIn(ExperimentalCoroutinesApi::class)
class ThemePreferenceUseCaseTest {
    private val repository = InMemoryThemePreferenceRepository()
    private val observeThemePreference = ObserveThemePreferenceUseCase(repository)
    private val setThemePreference = SetThemePreferenceUseCase(repository)

    @Test
    fun defaultsToDarkTheme() {
        assertEquals(ThemePreferenceEnum.DARK, observeThemePreference().value)
    }

    @Test
    fun newRepositoryStartsDarkAfterLightSelection() = runTest {
        setThemePreference(ThemePreferenceEnum.LIGHT)
        assertEquals(ThemePreferenceEnum.LIGHT, observeThemePreference().value)
        assertEquals(ThemePreferenceEnum.DARK, InMemoryThemePreferenceRepository().preference.value)
    }

    @Test
    fun updatesTheSameSourceOfTruth() = runTest {
        val preference = observeThemePreference()
        setThemePreference(ThemePreferenceEnum.DARK)
        assertEquals(ThemePreferenceEnum.DARK, preference.value)
        setThemePreference(ThemePreferenceEnum.LIGHT)
        assertEquals(ThemePreferenceEnum.LIGHT, preference.value)
        setThemePreference(ThemePreferenceEnum.SYSTEM)
        assertEquals(ThemePreferenceEnum.SYSTEM, preference.value)
    }
}
