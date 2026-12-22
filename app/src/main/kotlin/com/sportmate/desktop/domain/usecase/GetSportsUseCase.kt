package com.sportmate.desktop.domain.usecase

import com.sportmate.desktop.domain.repository.SportRepository

internal class GetSportsUseCase(private val repository: SportRepository) {
    suspend operator fun invoke() =
        repository.sports()
}
