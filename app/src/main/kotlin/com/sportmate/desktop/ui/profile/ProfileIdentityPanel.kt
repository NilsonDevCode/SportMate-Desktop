package com.sportmate.desktop.ui.profile

import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import com.sportmate.desktop.core.component.SportMatePanel
import com.sportmate.desktop.domain.model.MunicipalProfileBo
import com.sportmate.desktop.generated.resources.Res
import com.sportmate.desktop.generated.resources.account_profile_account
import com.sportmate.desktop.generated.resources.account_profile_email
import com.sportmate.desktop.generated.resources.account_profile_name
import com.sportmate.desktop.generated.resources.account_profile_role
import org.jetbrains.compose.resources.stringResource

@Composable
internal fun ProfileIdentityPanel(profile: MunicipalProfileBo) {
    SportMatePanel(modifier = Modifier.fillMaxWidth()) {
        Text(stringResource(Res.string.account_profile_account), style = MaterialTheme.typography.titleLarge)
        Text(stringResource(Res.string.account_profile_name, profile.firstName, profile.lastName))
        Text(stringResource(Res.string.account_profile_email, profile.email))
        Text(stringResource(Res.string.account_profile_role), style = MaterialTheme.typography.bodyMedium)
    }
}
