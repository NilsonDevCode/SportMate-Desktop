package com.sportmate.desktop.ui.profile

import com.sportmate.desktop.domain.model.MunicipalProfileBo
import com.sportmate.desktop.domain.model.NetworkFailureEnum

internal data class ProfileUiState(
    val profile: MunicipalProfileBo? = null,
    val isLoading: Boolean = false,
    val isSaving: Boolean = false,
    val loadFailure: NetworkFailureEnum? = null,
    val passwordFailure: NetworkFailureEnum? = null,
    val passwordChanged: Boolean = false,
) {
    val isSessionInvalid: Boolean get() = passwordChanged ||
        loadFailure == NetworkFailureEnum.UNAUTHENTICATED || passwordFailure == NetworkFailureEnum.UNAUTHENTICATED
}
