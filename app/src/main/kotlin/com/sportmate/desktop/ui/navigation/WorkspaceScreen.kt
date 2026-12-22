package com.sportmate.desktop.ui.navigation

import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import com.sportmate.desktop.core.component.LogoutConfirmationDialog
import androidx.compose.ui.Modifier
import com.sportmate.desktop.domain.model.ThemePreferenceEnum

@Composable
internal fun WorkspaceScreen(
    destination: WorkspaceDestinationEnum,
    onNavigate: (WorkspaceDestinationEnum) -> Unit,
    darkTheme: Boolean,
    onThemePreferenceChange: (ThemePreferenceEnum) -> Unit,
    context: com.sportmate.desktop.domain.model.MunicipalContextBo,
    onLogout: () -> Unit,
    loading: Boolean,
) {
    var confirmLogout by remember(context.townHallId) { mutableStateOf(false) }
    if (confirmLogout) {
        LogoutConfirmationDialog(
            onDismiss = { confirmLogout = false },
            onConfirm = { confirmLogout = false; onLogout() },
            enabled = !loading,
        )
    }
    Surface(modifier = Modifier.fillMaxSize(), color = MaterialTheme.colorScheme.background) {
        Row {
            WorkspaceSidebar(destination, onNavigate, { confirmLogout = true }, loading)
            WorkspaceContent(destination, onNavigate, darkTheme, onThemePreferenceChange, context, Modifier.weight(com.sportmate.desktop.core.theme.SportMateDimension.EQUAL_PANEL_WEIGHT))
        }
    }
}
