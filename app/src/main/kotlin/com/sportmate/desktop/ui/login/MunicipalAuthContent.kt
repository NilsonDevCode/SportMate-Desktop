package com.sportmate.desktop.ui.login

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import com.sportmate.desktop.core.component.SportMatePasswordField
import com.sportmate.desktop.core.component.SportMatePrimaryButton
import com.sportmate.desktop.core.component.SportMateSecondaryButton
import com.sportmate.desktop.core.component.SportMateTextField
import com.sportmate.desktop.core.theme.SportMateDimension
import com.sportmate.desktop.generated.resources.session_retry
import com.sportmate.desktop.generated.resources.session_loading
import com.sportmate.desktop.generated.resources.Res
import com.sportmate.desktop.generated.resources.auth_back
import com.sportmate.desktop.generated.resources.auth_change
import com.sportmate.desktop.generated.resources.auth_confirm
import com.sportmate.desktop.generated.resources.auth_email
import com.sportmate.desktop.generated.resources.auth_initial_title
import com.sportmate.desktop.generated.resources.auth_loading
import com.sportmate.desktop.generated.resources.auth_login
import com.sportmate.desktop.generated.resources.mfa_enroll
import com.sportmate.desktop.generated.resources.mfa_verify
import com.sportmate.desktop.generated.resources.mfa_verified
import com.sportmate.desktop.generated.resources.mfa_verified_description
import com.sportmate.desktop.generated.resources.mfa_logout
import com.sportmate.desktop.ui.mfa.MfaContent
import com.sportmate.desktop.generated.resources.auth_mfa_title
import com.sportmate.desktop.generated.resources.auth_new_password
import com.sportmate.desktop.generated.resources.auth_password
import com.sportmate.desktop.generated.resources.auth_title
import org.jetbrains.compose.resources.stringResource

@Composable
internal fun MunicipalAuthContent(
    state: MunicipalAuthUiState,
    onEmail: (String) -> Unit,
    onPassword: (String) -> Unit,
    onConfirmation: (String) -> Unit,
    onCode: (String) -> Unit,
    onSubmit: () -> Unit,
    onReset: () -> Unit,
) {
    val login = state.stage == MunicipalAuthStageEnum.LOGIN
    val verified = state.stage == MunicipalAuthStageEnum.VERIFIED
    val pending = state.stage == MunicipalAuthStageEnum.MFA_ENROLLMENT || state.stage == MunicipalAuthStageEnum.MFA_VERIFY
    val title = when (state.stage) {
        MunicipalAuthStageEnum.LOGIN -> Res.string.auth_title
        MunicipalAuthStageEnum.INITIAL_PASSWORD -> Res.string.auth_initial_title
        MunicipalAuthStageEnum.MFA_ENROLLMENT, MunicipalAuthStageEnum.MFA_VERIFY -> Res.string.auth_mfa_title
        MunicipalAuthStageEnum.VERIFIED -> Res.string.mfa_verified
    }
    Column(verticalArrangement = Arrangement.spacedBy(SportMateDimension.spacingMedium)) {
        Text(stringResource(title), style = MaterialTheme.typography.headlineMedium)
        if (verified) {
            Text(stringResource(Res.string.session_loading))
            state.error?.let { MunicipalAuthErrorText(it) }
            if (!state.loading) SportMatePrimaryButton(stringResource(Res.string.session_retry), onSubmit, Modifier.fillMaxWidth())
        } else if (pending) {
            MfaContent(state, onCode)
            state.error?.let { MunicipalAuthErrorText(it) }
            val action = if (state.loading) Res.string.auth_loading else if (state.stage == MunicipalAuthStageEnum.MFA_ENROLLMENT && state.enrollmentUri == null) Res.string.mfa_enroll else Res.string.mfa_verify
            SportMatePrimaryButton(stringResource(action), onSubmit, Modifier.fillMaxWidth(), enabled = !state.loading)
        } else {
            if (login) SportMateTextField(state.email, onEmail, stringResource(Res.string.auth_email), Modifier.fillMaxWidth(), enabled = !state.loading)
            SportMatePasswordField(state.password, onPassword, stringResource(if (login) Res.string.auth_password else Res.string.auth_new_password), !state.loading, Modifier.fillMaxWidth())
            if (!login) SportMatePasswordField(state.confirmation, onConfirmation, stringResource(Res.string.auth_confirm), !state.loading, Modifier.fillMaxWidth())
            state.error?.let { MunicipalAuthErrorText(it) }
            val action = if (state.loading) Res.string.auth_loading else if (login) Res.string.auth_login else Res.string.auth_change
            SportMatePrimaryButton(stringResource(action), onSubmit, Modifier.fillMaxWidth(), enabled = !state.loading)
        }
        if (!login && !state.loading) SportMateSecondaryButton(stringResource(if (verified) Res.string.mfa_logout else Res.string.auth_back), onReset, Modifier.fillMaxWidth())
    }
}
