package com.sportmate.desktop.ui.profile

import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import com.sportmate.desktop.core.component.SportMateBrandBanner
import com.sportmate.desktop.core.component.SportMatePanel
import com.sportmate.desktop.core.component.SportMateSecondaryButton
import com.sportmate.desktop.domain.model.MunicipalContextBo
import com.sportmate.desktop.generated.resources.Res
import com.sportmate.desktop.generated.resources.account_profile_description
import com.sportmate.desktop.generated.resources.account_profile_logout
import com.sportmate.desktop.generated.resources.account_profile_password_changed
import com.sportmate.desktop.generated.resources.account_profile_title
import com.sportmate.desktop.ui.dashboard.DashboardTerritoryPanel
import com.sportmate.desktop.ui.event.EventsErrorPanel
import com.sportmate.desktop.ui.event.EventsLoadingPanel
import org.jetbrains.compose.resources.stringResource

@Composable
internal fun ProfileScreen(
    state: ProfileUiState,
    context: MunicipalContextBo,
    onRefresh: () -> Unit,
    onSubmit: (String, String, String) -> Unit,
    onLogout: () -> Unit,
) {
    SportMateBrandBanner(stringResource(Res.string.account_profile_title), stringResource(Res.string.account_profile_description))
    DashboardTerritoryPanel(context)
    when {
        state.passwordChanged -> Text(stringResource(Res.string.account_profile_password_changed), style = MaterialTheme.typography.titleMedium)
        state.isLoading || state.isSaving -> EventsLoadingPanel()
        state.loadFailure != null -> EventsErrorPanel(state.loadFailure, onRefresh)
        state.profile != null && !state.isSessionInvalid -> {
            ProfileIdentityPanel(state.profile)
            ProfilePasswordPanel(state.passwordFailure, onSubmit)
        }
    }
    SportMatePanel(modifier = Modifier.fillMaxWidth()) {
        SportMateSecondaryButton(stringResource(Res.string.account_profile_logout), onLogout, enabled = !state.isSaving && !state.isSessionInvalid)
    }
}
