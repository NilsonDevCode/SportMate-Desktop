package com.sportmate.desktop.ui.login

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import com.sportmate.desktop.generated.resources.Res
import com.sportmate.desktop.generated.resources.auth_connection
import com.sportmate.desktop.generated.resources.auth_expired
import com.sportmate.desktop.generated.resources.auth_invalid
import com.sportmate.desktop.generated.resources.auth_policy
import com.sportmate.desktop.generated.resources.auth_rejected
import com.sportmate.desktop.generated.resources.auth_server
import com.sportmate.desktop.generated.resources.auth_throttled
import com.sportmate.desktop.generated.resources.mfa_rejected
import com.sportmate.desktop.generated.resources.mfa_logout_unconfirmed
import org.jetbrains.compose.resources.stringResource

@Composable
internal fun MunicipalAuthErrorText(error: MunicipalAuthErrorEnum) {
    val resource = when (error) {
        MunicipalAuthErrorEnum.INVALID_INPUT -> Res.string.auth_invalid
        MunicipalAuthErrorEnum.PASSWORD_POLICY -> Res.string.auth_policy
        MunicipalAuthErrorEnum.EXPIRED -> Res.string.auth_expired
        MunicipalAuthErrorEnum.REJECTED -> Res.string.auth_rejected
        MunicipalAuthErrorEnum.THROTTLED -> Res.string.auth_throttled
        MunicipalAuthErrorEnum.CONNECTION -> Res.string.auth_connection
        MunicipalAuthErrorEnum.SERVER -> Res.string.auth_server
        MunicipalAuthErrorEnum.MFA_REJECTED -> Res.string.mfa_rejected
        MunicipalAuthErrorEnum.LOGOUT_UNCONFIRMED -> Res.string.mfa_logout_unconfirmed
    }
    Text(stringResource(resource), color = MaterialTheme.colorScheme.error)
}
