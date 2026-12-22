package com.sportmate.desktop.ui.login

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.sportmate.desktop.domain.model.MunicipalAccessStateEnum
import com.sportmate.desktop.domain.model.MunicipalChallengeBo
import com.sportmate.desktop.domain.model.MunicipalPasswordPolicy
import com.sportmate.desktop.domain.model.NetworkFailureEnum
import com.sportmate.desktop.domain.model.NetworkResult
import com.sportmate.desktop.domain.usecase.ChangeInitialPasswordUseCase
import com.sportmate.desktop.domain.usecase.LoginMunicipalUseCase
import com.sportmate.desktop.domain.model.TotpCodePolicy
import com.sportmate.desktop.domain.usecase.EnrollMunicipalMfaUseCase
import com.sportmate.desktop.domain.usecase.VerifyMunicipalMfaUseCase
import com.sportmate.desktop.domain.usecase.LogoutMunicipalUseCase
import java.time.Instant
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

internal class MunicipalAuthViewModel(
    private val login: LoginMunicipalUseCase,
    private val changePassword: ChangeInitialPasswordUseCase,
    private val enrollMfa: EnrollMunicipalMfaUseCase,
    private val verifyMfa: VerifyMunicipalMfaUseCase,
    private val logout: LogoutMunicipalUseCase,
    private val coordinator: com.sportmate.desktop.domain.usecase.MunicipalSessionCoordinator,
) : ViewModel() {
    val uiState: StateFlow<MunicipalAuthUiState>
        field = MutableStateFlow(MunicipalAuthUiState())
    private var challenge: MunicipalChallengeBo? = null
    init {
        uiState.value = MunicipalAuthUiState(stage = MunicipalAuthStageEnum.VERIFIED, loading = true)
        viewModelScope.launch {
            applyContext(coordinator.restore())
            while (true) {
                kotlinx.coroutines.delay(CONTEXT_CHECK_MILLIS)
                if (uiState.value.context != null && !uiState.value.loading) {
                    uiState.value = uiState.value.copy(loading = true)
                    applyContext(coordinator.context())
                }
            }
        }
    }

    private fun applyContext(result: NetworkResult<com.sportmate.desktop.domain.model.MunicipalContextBo>) {
        uiState.value = when (result) {
            is NetworkResult.Success -> MunicipalAuthUiState(stage = MunicipalAuthStageEnum.VERIFIED, context = result.value)
            is NetworkResult.Failure -> when (result.kind) {
                NetworkFailureEnum.UNAUTHENTICATED -> MunicipalAuthUiState()
                NetworkFailureEnum.FORBIDDEN -> MunicipalAuthUiState(error = MunicipalAuthErrorEnum.REJECTED)
                else -> MunicipalAuthUiState(stage = MunicipalAuthStageEnum.VERIFIED, error = MunicipalAuthErrorEnum.SERVER)
            }
        }
    }

    fun retryContext() {
        if (uiState.value.loading) return
        uiState.value = uiState.value.copy(loading = true)
        viewModelScope.launch { applyContext(coordinator.context()) }
    }

    private companion object { const val CONTEXT_CHECK_MILLIS = 60_000L }

    fun onCode(value: String) {
        if (!uiState.value.loading && value.length <= TotpCodePolicy.LENGTH && value.all { it in '0'..'9' }) {
            uiState.value = uiState.value.copy(code = value, error = null)
        }
    }

    private fun activeChallenge(): MunicipalChallengeBo? {
        val current = challenge
        if (current != null && current.expiresAt.isAfter(Instant.now())) return current
        reset()
        uiState.value = uiState.value.copy(error = MunicipalAuthErrorEnum.EXPIRED)
        return null
    }

    private fun requestEnrollment() {
        val current = activeChallenge() ?: return
        uiState.value = uiState.value.copy(loading = true, error = null)
        viewModelScope.launch {
            when (val result = enrollMfa(current.challengeToken)) {
                is NetworkResult.Success -> uiState.value = uiState.value.copy(loading = false, enrollmentUri = result.value)
                is NetworkResult.Failure -> reject(result)
            }
        }
    }

    private fun submitMfa(state: MunicipalAuthUiState) {
        val current = activeChallenge() ?: return
        if (!TotpCodePolicy.accepts(state.code)) {
            uiState.value = state.copy(error = MunicipalAuthErrorEnum.INVALID_INPUT)
            return
        }
        uiState.value = state.copy(loading = true, code = "", error = null)
        viewModelScope.launch {
            when (val result = verifyMfa(current.challengeToken, state.code)) {
                is NetworkResult.Success -> {
                    challenge = null
                    uiState.value = MunicipalAuthUiState(stage = MunicipalAuthStageEnum.VERIFIED, loading = true)
                    applyContext(coordinator.start(result.value))
                }
                is NetworkResult.Failure -> rejectMfa(result)
            }
        }
    }

    private fun rejectMfa(failure: NetworkResult.Failure) {
        if (failure.kind == NetworkFailureEnum.INVALID_INPUT && challenge?.expiresAt?.isAfter(Instant.now()) == true) {
            uiState.value = uiState.value.copy(loading = false, error = MunicipalAuthErrorEnum.MFA_REJECTED)
        } else reject(failure)
    }

    private fun endSession() {
        uiState.value = MunicipalAuthUiState(stage = MunicipalAuthStageEnum.VERIFIED, loading = true)
        viewModelScope.launch {
            val confirmed = coordinator.logout()
            challenge = null
            uiState.value = MunicipalAuthUiState(error = if (confirmed) null else MunicipalAuthErrorEnum.LOGOUT_UNCONFIRMED)
        }
    }

    fun onEmail(value: String) { if (!uiState.value.loading) uiState.value = uiState.value.copy(email = value, error = null) }
    fun onPassword(value: String) { if (!uiState.value.loading) uiState.value = uiState.value.copy(password = value, error = null) }
    fun onConfirmation(value: String) { if (!uiState.value.loading) uiState.value = uiState.value.copy(confirmation = value, error = null) }

    fun reset() {
        if (uiState.value.loading) return
        if (uiState.value.stage == MunicipalAuthStageEnum.VERIFIED) { endSession(); return }
        challenge = null
        uiState.value = MunicipalAuthUiState()
    }

    fun submit() {
        val state = uiState.value
        if (state.loading) return
        when (state.stage) {
            MunicipalAuthStageEnum.LOGIN -> submitLogin(state)
            MunicipalAuthStageEnum.INITIAL_PASSWORD -> submitPassword(state)
            MunicipalAuthStageEnum.MFA_ENROLLMENT -> if (state.enrollmentUri == null) requestEnrollment() else submitMfa(state)
            MunicipalAuthStageEnum.MFA_VERIFY -> submitMfa(state)
            MunicipalAuthStageEnum.VERIFIED -> retryContext()
        }
    }

    private fun submitLogin(state: MunicipalAuthUiState) {
        if (state.email.isBlank() || state.password.isBlank()) {
            uiState.value = state.copy(error = MunicipalAuthErrorEnum.INVALID_INPUT)
            return
        }
        execute { login(state.email.trim(), state.password) }
    }

    private fun submitPassword(state: MunicipalAuthUiState) {
        val current = challenge
        if (current == null || !current.expiresAt.isAfter(Instant.now())) {
            reset()
            uiState.value = uiState.value.copy(error = MunicipalAuthErrorEnum.EXPIRED)
            return
        }
        if (!MunicipalPasswordPolicy.accepts(state.password, state.confirmation)) {
            uiState.value = state.copy(error = MunicipalAuthErrorEnum.PASSWORD_POLICY)
            return
        }
        execute { changePassword(current.challengeToken, state.password, state.confirmation) }
    }

    private fun execute(operation: suspend () -> NetworkResult<MunicipalChallengeBo>) {
        uiState.value = uiState.value.copy(loading = true, password = "", confirmation = "", error = null)
        viewModelScope.launch {
            when (val result = operation()) {
                is NetworkResult.Success -> acceptChallenge(result.value)
                is NetworkResult.Failure -> reject(result)
            }
        }
    }

    private fun acceptChallenge(value: MunicipalChallengeBo) {
        challenge = value
        val stage = when (value.state) {
            MunicipalAccessStateEnum.PASSWORD_CHANGE_REQUIRED -> MunicipalAuthStageEnum.INITIAL_PASSWORD
            MunicipalAccessStateEnum.MFA_ENROLLMENT_REQUIRED -> MunicipalAuthStageEnum.MFA_ENROLLMENT
            MunicipalAccessStateEnum.READY -> MunicipalAuthStageEnum.MFA_VERIFY
        }
        uiState.value = MunicipalAuthUiState(stage = stage, email = uiState.value.email)
    }

    private fun reject(failure: NetworkResult.Failure) {
        val error = when (failure.kind) {
            NetworkFailureEnum.THROTTLED -> MunicipalAuthErrorEnum.THROTTLED
            NetworkFailureEnum.UNAUTHENTICATED, NetworkFailureEnum.FORBIDDEN -> MunicipalAuthErrorEnum.REJECTED
            NetworkFailureEnum.CONNECTION, NetworkFailureEnum.TIMEOUT -> MunicipalAuthErrorEnum.CONNECTION
            NetworkFailureEnum.INVALID_INPUT -> MunicipalAuthErrorEnum.INVALID_INPUT
            else -> MunicipalAuthErrorEnum.SERVER
        }
        challenge = null
        uiState.value = MunicipalAuthUiState(email = uiState.value.email, error = error)
    }

    override fun onCleared() {
        challenge = null
        uiState.value = MunicipalAuthUiState()
        super.onCleared()
    }
}
