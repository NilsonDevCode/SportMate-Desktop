package com.sportmate.desktop.domain.repository

import com.sportmate.desktop.domain.model.ThemePreferenceEnum
import kotlinx.coroutines.flow.StateFlow

internal interface ThemePreferenceRepository {
    val preference: StateFlow<ThemePreferenceEnum>

    suspend fun setPreference(preference: ThemePreferenceEnum)
}
