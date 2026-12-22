package com.sportmate.desktop.ui.mfa

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import com.sportmate.desktop.core.component.SportMateTextField
import com.sportmate.desktop.core.theme.SportMateDimension
import com.sportmate.desktop.generated.resources.Res
import com.sportmate.desktop.generated.resources.mfa_start_description
import com.sportmate.desktop.generated.resources.mfa_scan
import com.sportmate.desktop.generated.resources.mfa_enter_code
import com.sportmate.desktop.generated.resources.mfa_code
import com.sportmate.desktop.ui.login.MunicipalAuthStageEnum
import com.sportmate.desktop.ui.login.MunicipalAuthUiState
import org.jetbrains.compose.resources.stringResource

@Composable
internal fun MfaContent(state: MunicipalAuthUiState, onCode: (String) -> Unit) {
    Column(verticalArrangement = Arrangement.spacedBy(SportMateDimension.spacingMedium)) {
        if (state.stage == MunicipalAuthStageEnum.MFA_ENROLLMENT && state.enrollmentUri == null) {
            Text(stringResource(Res.string.mfa_start_description))
        } else {
            state.enrollmentUri?.let { uri ->
                Text(stringResource(Res.string.mfa_scan))
                MfaQrCode(uri)
            }
            Text(stringResource(Res.string.mfa_enter_code))
            SportMateTextField(state.code, onCode, stringResource(Res.string.mfa_code), Modifier.fillMaxWidth(), enabled = !state.loading)
        }
    }
}
