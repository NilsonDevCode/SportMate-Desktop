package com.sportmate.desktop.ui.login

internal class MunicipalAuthUiState(
    val stage: MunicipalAuthStageEnum = MunicipalAuthStageEnum.LOGIN,
    val email: String = "",
    val password: String = "",
    val confirmation: String = "",
    val loading: Boolean = false,
    val error: MunicipalAuthErrorEnum? = null,
    val code: String = "",
    val enrollmentUri: String? = null,
    val context: com.sportmate.desktop.domain.model.MunicipalContextBo? = null,
) {
    fun copy(
        stage: MunicipalAuthStageEnum = this.stage,
        email: String = this.email,
        password: String = this.password,
        confirmation: String = this.confirmation,
        loading: Boolean = this.loading,
        error: MunicipalAuthErrorEnum? = this.error,
        code: String = this.code,
        enrollmentUri: String? = this.enrollmentUri,
        context: com.sportmate.desktop.domain.model.MunicipalContextBo? = this.context,
    ) = MunicipalAuthUiState(stage, email, password, confirmation, loading, error, code, enrollmentUri, context)
}
