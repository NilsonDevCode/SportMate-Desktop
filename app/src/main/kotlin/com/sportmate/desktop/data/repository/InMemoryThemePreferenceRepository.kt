package com.sportmate.desktop.data.repository

import com.sportmate.desktop.domain.model.ThemePreferenceEnum
import com.sportmate.desktop.domain.repository.ThemePreferenceRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow

internal class InMemoryThemePreferenceRepository : ThemePreferenceRepository {
    private val mutablePreference = MutableStateFlow(ThemePreferenceEnum.DARK)
    override val preference: StateFlow<ThemePreferenceEnum> = mutablePreference.asStateFlow()

    override suspend fun setPreference(preference: ThemePreferenceEnum) {
        mutablePreference.value = preference
    }
}
