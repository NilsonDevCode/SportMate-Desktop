package com.sportmate.desktop

import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.sportmate.desktop.core.theme.SportMateTheme
import com.sportmate.desktop.di.AppContainer
import com.sportmate.desktop.ui.AppViewModel
import com.sportmate.desktop.ui.login.MunicipalAuthScreen
import com.sportmate.desktop.ui.login.MunicipalAuthViewModel
import com.sportmate.desktop.ui.navigation.WorkspaceDestinationEnum
import com.sportmate.desktop.ui.navigation.WorkspaceScreen
import com.sportmate.desktop.ui.setting.SettingsScreen
import com.sportmate.desktop.ui.setting.SettingsViewModel

@Composable
fun App() {
    val container = remember { AppContainer() }
    DisposableEffect(container) { onDispose { container.close() } }
    val appViewModel: AppViewModel = viewModel { container.createAppViewModel() }
    val authViewModel: MunicipalAuthViewModel = viewModel { container.createMunicipalAuthViewModel() }
    val settingsViewModel: SettingsViewModel = viewModel { container.createSettingsViewModel() }
    val settingsState by settingsViewModel.uiState.collectAsStateWithLifecycle()
    val uiState by appViewModel.uiState.collectAsStateWithLifecycle()
    val darkTheme = uiState.isDarkTheme
    val authState by authViewModel.uiState.collectAsStateWithLifecycle()
    val context = authState.context
    LaunchedEffect(context == null) {
        if (context == null) appViewModel.onNavigate(WorkspaceDestinationEnum.DASHBOARD)
    }
    SportMateTheme(darkTheme = darkTheme) {
        if (context == null) {
            MunicipalAuthScreen(authViewModel, darkTheme, settingsViewModel::selectTheme)
        } else {
            WorkspaceScreen(
                destination = uiState.destination,
                onNavigate = appViewModel::onNavigate,
                settingsContent = { SettingsScreen(settingsState, settingsViewModel::selectTheme) },
                context = context,
                onLogout = authViewModel::reset,
                loading = authState.loading,
                createProfileViewModel = container::createProfileViewModel,
                createDashboardViewModel = container::createDashboardViewModel,
                createEventsViewModel = container::createEventsViewModel,
                createEventDetailViewModel = container::createEventDetailViewModel,
                createEventEditorViewModel = container::createEventEditorViewModel,
                onSessionInvalidated = authViewModel::retryContext,
            )
        }
    }
}
