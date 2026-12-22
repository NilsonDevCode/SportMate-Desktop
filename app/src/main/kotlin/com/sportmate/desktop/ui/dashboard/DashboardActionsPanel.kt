package com.sportmate.desktop.ui.dashboard

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import com.sportmate.desktop.core.component.SportMatePanel
import com.sportmate.desktop.core.component.SportMatePrimaryButton
import com.sportmate.desktop.core.component.SportMateSecondaryButton
import com.sportmate.desktop.core.theme.SportMateDimension
import com.sportmate.desktop.generated.resources.Res
import com.sportmate.desktop.generated.resources.dashboard_actions
import com.sportmate.desktop.generated.resources.nav_create_event
import com.sportmate.desktop.generated.resources.nav_events
import com.sportmate.desktop.ui.navigation.WorkspaceDestinationEnum
import org.jetbrains.compose.resources.stringResource

@Composable
internal fun DashboardActionsPanel(onNavigate: (WorkspaceDestinationEnum) -> Unit) {
    SportMatePanel(modifier = Modifier.fillMaxWidth()) {
        Text(stringResource(Res.string.dashboard_actions), style = MaterialTheme.typography.titleLarge)
        Row(horizontalArrangement = Arrangement.spacedBy(SportMateDimension.spacingMedium)) {
            SportMatePrimaryButton(
                stringResource(Res.string.nav_create_event),
                { onNavigate(WorkspaceDestinationEnum.CREATE_EVENT) },
            )
            SportMateSecondaryButton(
                stringResource(Res.string.nav_events),
                { onNavigate(WorkspaceDestinationEnum.EVENTS) },
            )
        }
    }
}
