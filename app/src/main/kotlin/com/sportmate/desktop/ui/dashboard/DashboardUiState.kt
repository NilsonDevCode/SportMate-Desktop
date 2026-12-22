package com.sportmate.desktop.ui.dashboard

import com.sportmate.desktop.domain.model.EventBo
import com.sportmate.desktop.domain.model.MunicipalContextBo
import com.sportmate.desktop.domain.model.NetworkFailureEnum
import com.sportmate.desktop.domain.model.NetworkResult

internal data class DashboardUiState(
    val context: MunicipalContextBo,
    val upcoming: List<EventBo> = emptyList(),
    val isLoading: Boolean = true,
    val failure: NetworkResult.Failure? = null,
) {
    val isSessionInvalid: Boolean get() = failure?.kind == NetworkFailureEnum.UNAUTHENTICATED
}
