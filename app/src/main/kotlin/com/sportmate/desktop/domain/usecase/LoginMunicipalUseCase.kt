package com.sportmate.desktop.domain.usecase

import com.sportmate.desktop.domain.repository.MunicipalAuthRepository

internal class LoginMunicipalUseCase(private val repository: MunicipalAuthRepository) {
    suspend operator fun invoke(email: String, password: String) = repository.login(email, password)
}
