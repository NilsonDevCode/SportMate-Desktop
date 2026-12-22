package com.sportmate.desktop.domain.usecase

import com.sportmate.desktop.domain.repository.MunicipalMfaRepository

internal class VerifyMunicipalMfaUseCase(private val repository: MunicipalMfaRepository) {
    suspend operator fun invoke(token: String, code: String) = repository.verify(token, code)
}
