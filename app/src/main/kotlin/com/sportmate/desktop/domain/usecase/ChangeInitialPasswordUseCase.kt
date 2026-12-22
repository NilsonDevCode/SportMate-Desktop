package com.sportmate.desktop.domain.usecase

import com.sportmate.desktop.domain.repository.MunicipalAuthRepository

internal class ChangeInitialPasswordUseCase(private val repository: MunicipalAuthRepository) {
    suspend operator fun invoke(token: String, password: String, confirmation: String) = repository.changeInitialPassword(token, password, confirmation)
}
