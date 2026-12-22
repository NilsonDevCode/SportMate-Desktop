package com.sportmate.desktop.ui.navigation

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import com.sportmate.desktop.core.theme.SportMateDimension
import com.sportmate.desktop.domain.model.MunicipalContextBo

@Composable
internal fun WorkspaceContent(
    destination: WorkspaceDestinationEnum,
    onNavigate: (WorkspaceDestinationEnum) -> Unit,
    settingsContent: @Composable () -> Unit,
    context: MunicipalContextBo,
    modifier: Modifier = Modifier,
    profileContent: @Composable () -> Unit,
    dashboardContent: @Composable () -> Unit,
    eventsContent: @Composable (Modifier) -> Unit,
) {
    Column(modifier = modifier.fillMaxSize()) {
        WorkspaceHeader(destination, context)
        if (destination == WorkspaceDestinationEnum.EVENTS || destination == WorkspaceDestinationEnum.CREATE_EVENT ||
            destination == WorkspaceDestinationEnum.HISTORY) {
            eventsContent(Modifier.weight(SportMateDimension.EQUAL_PANEL_WEIGHT))
        } else {
            Column(
                modifier = Modifier.weight(SportMateDimension.EQUAL_PANEL_WEIGHT)
                    .verticalScroll(rememberScrollState()).padding(SportMateDimension.spacingLarge),
                verticalArrangement = Arrangement.spacedBy(SportMateDimension.spacingMedium),
            ) {
                when (destination) {
                    WorkspaceDestinationEnum.PROFILE -> profileContent()
                    WorkspaceDestinationEnum.DASHBOARD -> dashboardContent()
                    WorkspaceDestinationEnum.SETTINGS -> settingsContent()
                    else -> WorkspacePendingContent(destination)
                }
            }
        }
    }
}
