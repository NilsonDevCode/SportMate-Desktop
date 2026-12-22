package com.sportmate.desktop.domain.usecase

import com.sportmate.desktop.domain.model.ThemePreferenceEnum
import com.sportmate.desktop.domain.repository.ThemePreferenceRepository
import kotlinx.coroutines.flow.StateFlow

internal class ObserveThemePreferenceUseCase(
    private val repository: ThemePreferenceRepository,
) {
    operator fun invoke(): StateFlow<ThemePreferenceEnum> = repository.preference
}
