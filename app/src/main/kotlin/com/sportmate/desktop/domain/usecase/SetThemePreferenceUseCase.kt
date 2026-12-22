package com.sportmate.desktop.domain.usecase

import com.sportmate.desktop.domain.model.ThemePreferenceEnum
import com.sportmate.desktop.domain.repository.ThemePreferenceRepository

internal class SetThemePreferenceUseCase(
    private val repository: ThemePreferenceRepository,
) {
    suspend operator fun invoke(preference: ThemePreferenceEnum) {
        repository.setPreference(preference)
    }
}
