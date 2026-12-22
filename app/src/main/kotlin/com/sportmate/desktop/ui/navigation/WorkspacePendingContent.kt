package com.sportmate.desktop.ui.navigation

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import com.sportmate.desktop.core.component.SportMatePanel
import org.jetbrains.compose.resources.stringResource
import com.sportmate.desktop.generated.resources.Res
import com.sportmate.desktop.generated.resources.nav_pending

@Composable
internal fun WorkspacePendingContent(destination: WorkspaceDestinationEnum) {
    SportMatePanel {
        Text(stringResource(destination.label), style = MaterialTheme.typography.titleLarge)
        Text(stringResource(Res.string.nav_pending))
    }
}
