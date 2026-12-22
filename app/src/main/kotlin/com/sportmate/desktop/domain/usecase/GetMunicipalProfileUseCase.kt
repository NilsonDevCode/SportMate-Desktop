package com.sportmate.desktop.domain.usecase

import com.sportmate.desktop.domain.repository.MunicipalProfileRepository

internal class GetMunicipalProfileUseCase(private val repository: MunicipalProfileRepository) {
    suspend operator fun invoke() = repository.profile()
}
