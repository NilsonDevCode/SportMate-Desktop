package com.sportmate.desktop.ui.profile

import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import com.sportmate.desktop.core.component.SportMatePanel
import com.sportmate.desktop.core.component.SportMatePasswordField
import com.sportmate.desktop.core.component.SportMatePrimaryButton
import com.sportmate.desktop.domain.model.AccountPasswordPolicy
import com.sportmate.desktop.domain.model.NetworkFailureEnum
import com.sportmate.desktop.generated.resources.Res
import com.sportmate.desktop.generated.resources.account_profile_change_password
import com.sportmate.desktop.generated.resources.account_profile_confirmation
import com.sportmate.desktop.generated.resources.account_profile_current_password
import com.sportmate.desktop.generated.resources.account_profile_mfa
import com.sportmate.desktop.generated.resources.account_profile_new_password
import com.sportmate.desktop.generated.resources.account_profile_password_error
import com.sportmate.desktop.generated.resources.account_profile_password_hint
import com.sportmate.desktop.generated.resources.account_profile_security
import org.jetbrains.compose.resources.stringResource

@Composable
internal fun ProfilePasswordPanel(
    failure: NetworkFailureEnum?,
    onSubmit: (String, String, String) -> Unit,
) {
    var current by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }
    var confirmation by remember { mutableStateOf("") }
    SportMatePanel(modifier = Modifier.fillMaxWidth()) {
        Text(stringResource(Res.string.account_profile_security), style = MaterialTheme.typography.titleLarge)
        Text(stringResource(Res.string.account_profile_mfa))
        Text(stringResource(Res.string.account_profile_password_hint))
        SportMatePasswordField(current, { current = it }, stringResource(Res.string.account_profile_current_password), true, Modifier.fillMaxWidth())
        SportMatePasswordField(password, { password = it }, stringResource(Res.string.account_profile_new_password), true, Modifier.fillMaxWidth())
        SportMatePasswordField(confirmation, { confirmation = it }, stringResource(Res.string.account_profile_confirmation), true, Modifier.fillMaxWidth())
        if (failure != null) {
            Text(stringResource(Res.string.account_profile_password_error), color = MaterialTheme.colorScheme.error)
        }
        SportMatePrimaryButton(
            stringResource(Res.string.account_profile_change_password),
            { onSubmit(current, password, confirmation) },
            enabled = AccountPasswordPolicy.accepts(current, password, confirmation),
        )
    }
}
