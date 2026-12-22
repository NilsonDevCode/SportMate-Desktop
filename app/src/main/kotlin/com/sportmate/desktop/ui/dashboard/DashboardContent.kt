package com.sportmate.desktop.ui.dashboard

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import com.sportmate.desktop.core.component.SportMateBrandBanner
import com.sportmate.desktop.core.component.SportMatePanel
import com.sportmate.desktop.core.component.SportMatePrimaryButton
import com.sportmate.desktop.generated.resources.Res
import com.sportmate.desktop.generated.resources.dashboard_description
import com.sportmate.desktop.generated.resources.dashboard_events
import com.sportmate.desktop.generated.resources.dashboard_events_pending
import com.sportmate.desktop.generated.resources.dashboard_title
import com.sportmate.desktop.generated.resources.nav_events
import com.sportmate.desktop.ui.navigation.WorkspaceDestinationEnum
import org.jetbrains.compose.resources.stringResource

@Composable
internal fun DashboardContent(onNavigate: (WorkspaceDestinationEnum) -> Unit) {
    SportMateBrandBanner(
        stringResource(Res.string.dashboard_title),
        stringResource(Res.string.dashboard_description),
    )
    SportMatePanel {
        Text(stringResource(Res.string.dashboard_events), style = MaterialTheme.typography.titleLarge)
        Text(stringResource(Res.string.dashboard_events_pending))
        SportMatePrimaryButton(
            stringResource(Res.string.nav_events),
            { onNavigate(WorkspaceDestinationEnum.EVENTS) },
        )
    }
}
