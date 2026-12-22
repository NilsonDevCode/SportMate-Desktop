package com.sportmate.desktop.domain.usecase

import com.sportmate.desktop.domain.repository.MunicipalMfaRepository

internal class EnrollMunicipalMfaUseCase(private val repository: MunicipalMfaRepository) {
    suspend operator fun invoke(token: String) = repository.enroll(token)
}
