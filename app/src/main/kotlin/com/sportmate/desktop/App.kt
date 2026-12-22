package com.sportmate.desktop

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.sportmate.desktop.core.theme.SportMateTheme
import com.sportmate.desktop.di.AppContainer
import com.sportmate.desktop.ui.AppViewModel
import com.sportmate.desktop.ui.login.MunicipalAuthScreen
import com.sportmate.desktop.ui.login.MunicipalAuthViewModel

@Composable
fun App() {
    val container = remember { AppContainer() }
    DisposableEffect(container) { onDispose { container.close() } }
    val appViewModel: AppViewModel = viewModel { container.createAppViewModel() }
    val authViewModel: MunicipalAuthViewModel = viewModel { container.createMunicipalAuthViewModel() }
    val uiState by appViewModel.uiState.collectAsStateWithLifecycle()
    val darkTheme = uiState.isDarkTheme(isSystemInDarkTheme())
    val authState by authViewModel.uiState.collectAsStateWithLifecycle()
    val context = authState.context
    androidx.compose.runtime.LaunchedEffect(context == null) {
        if (context == null) appViewModel.onNavigate(com.sportmate.desktop.ui.navigation.WorkspaceDestinationEnum.DASHBOARD)
    }
    SportMateTheme(darkTheme = darkTheme) {
        if (context == null) MunicipalAuthScreen(authViewModel, darkTheme, appViewModel::onThemePreferenceChange)
        else com.sportmate.desktop.ui.navigation.WorkspaceScreen(uiState.destination, appViewModel::onNavigate, darkTheme, appViewModel::onThemePreferenceChange, context, authViewModel::reset, authState.loading)
    }
}
