package com.sportmate.desktop.domain.usecase

import com.sportmate.desktop.domain.repository.MunicipalMfaRepository

internal class LogoutMunicipalUseCase(private val repository: MunicipalMfaRepository) {
    suspend operator fun invoke(refreshToken: String) = repository.logout(refreshToken)
}
