package com.sportmate.desktop.ui.navigation

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import com.sportmate.desktop.core.component.SportMateLogo
import com.sportmate.desktop.core.theme.SportMateDimension
import com.sportmate.desktop.core.theme.SportMateObsidian
import com.sportmate.desktop.core.theme.SportMatePorcelain
import com.sportmate.desktop.generated.resources.Res
import com.sportmate.desktop.generated.resources.app_name
import com.sportmate.desktop.generated.resources.mfa_logout
import org.jetbrains.compose.resources.stringResource

@Composable
internal fun WorkspaceSidebar(destination: WorkspaceDestinationEnum, onNavigate: (WorkspaceDestinationEnum) -> Unit, onLogout: () -> Unit, loading: Boolean, navigationEnabled: Boolean = true) {
    Surface(
        modifier = Modifier.width(SportMateDimension.navigationWidth).fillMaxHeight(),
        color = SportMateObsidian,
        contentColor = SportMatePorcelain,
    ) {
        Column(
            modifier = Modifier.verticalScroll(rememberScrollState()).padding(SportMateDimension.spacingMedium),
            verticalArrangement = Arrangement.spacedBy(SportMateDimension.spacingSmall),
        ) {
            SportMateLogo(darkTheme = true, width = SportMateDimension.brandHeaderLogoWidth)
            Text(stringResource(Res.string.app_name), style = MaterialTheme.typography.titleLarge)
            WorkspaceDestinationEnum.entries.forEach { route ->
                WorkspaceNavigationItem(route, route == destination, enabled = navigationEnabled) { onNavigate(route) }
            }
            TextButton(onClick = onLogout, enabled = !loading) { Text(stringResource(Res.string.mfa_logout), color = SportMatePorcelain) }
        }
    }
}
