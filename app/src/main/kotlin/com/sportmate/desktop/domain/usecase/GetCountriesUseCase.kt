package com.sportmate.desktop.domain.usecase

import com.sportmate.desktop.domain.repository.GeographyRepository

internal class GetCountriesUseCase(private val repository: GeographyRepository) {
    suspend operator fun invoke() = repository.countries()
}
