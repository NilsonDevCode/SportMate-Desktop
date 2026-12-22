package com.sportmate.desktop.domain.usecase

import com.sportmate.desktop.domain.model.AccountPasswordPolicy
import com.sportmate.desktop.domain.model.NetworkFailureEnum
import com.sportmate.desktop.domain.model.NetworkResult
import com.sportmate.desktop.domain.repository.MunicipalProfileRepository

internal class ChangeAccountPasswordUseCase(private val repository: MunicipalProfileRepository) {
    suspend operator fun invoke(current: String, password: String, confirmation: String): NetworkResult<Unit> =
        if (AccountPasswordPolicy.accepts(current, password, confirmation)) {
            repository.changePassword(current, password, confirmation)
        } else NetworkResult.Failure(NetworkFailureEnum.INVALID_INPUT)
}
