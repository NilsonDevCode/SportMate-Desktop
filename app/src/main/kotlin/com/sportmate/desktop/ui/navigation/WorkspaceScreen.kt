package com.sportmate.desktop.ui.navigation

import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.lifecycle.ViewModelStore
import androidx.lifecycle.ViewModelStoreOwner
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.sportmate.desktop.core.component.LogoutConfirmationDialog
import com.sportmate.desktop.core.theme.SportMateDimension
import com.sportmate.desktop.domain.model.MunicipalContextBo
import com.sportmate.desktop.ui.dashboard.DashboardScreen
import com.sportmate.desktop.ui.dashboard.DashboardViewModel
import com.sportmate.desktop.ui.event.EventsRoute
import com.sportmate.desktop.ui.event.EventsViewModel
import com.sportmate.desktop.ui.eventdetail.EventDetailViewModel
import com.sportmate.desktop.ui.eventeditor.EventDiscardDialog
import com.sportmate.desktop.ui.eventeditor.EventEditorViewModel
import com.sportmate.desktop.ui.profile.ProfileScreen
import com.sportmate.desktop.ui.profile.ProfileViewModel

@Composable
internal fun WorkspaceScreen(
    destination: WorkspaceDestinationEnum,
    onNavigate: (WorkspaceDestinationEnum) -> Unit,
    settingsContent: @Composable () -> Unit,
    context: MunicipalContextBo,
    onLogout: () -> Unit,
    loading: Boolean,
    createProfileViewModel: () -> ProfileViewModel,
    createDashboardViewModel: (MunicipalContextBo) -> DashboardViewModel,
    createEventsViewModel: (MunicipalContextBo) -> EventsViewModel,
    createEventDetailViewModel: (MunicipalContextBo) -> EventDetailViewModel,
    createEventEditorViewModel: (MunicipalContextBo) -> EventEditorViewModel,
    onSessionInvalidated: () -> Unit,
) {
    val workspaceOwner = remember(context) {
        object : ViewModelStoreOwner {
            override val viewModelStore = ViewModelStore()
        }
    }
    DisposableEffect(workspaceOwner) { onDispose { workspaceOwner.viewModelStore.clear() } }
    val profile: ProfileViewModel = viewModel(viewModelStoreOwner = workspaceOwner) { createProfileViewModel() }
    val profileState by profile.uiState.collectAsStateWithLifecycle()
    val dashboard: DashboardViewModel = viewModel(viewModelStoreOwner = workspaceOwner) { createDashboardViewModel(context) }
    val dashboardState by dashboard.uiState.collectAsStateWithLifecycle()
    val events: EventsViewModel = viewModel(viewModelStoreOwner = workspaceOwner) { createEventsViewModel(context) }
    val detail: EventDetailViewModel = viewModel(viewModelStoreOwner = workspaceOwner) { createEventDetailViewModel(context) }
    val editor: EventEditorViewModel = viewModel(viewModelStoreOwner = workspaceOwner) { createEventEditorViewModel(context) }
    val navigator = remember(events, detail, editor) { WorkspaceEventsNavigator(events, detail, editor) }
    val listState by events.uiState.collectAsStateWithLifecycle()
    val detailState by detail.uiState.collectAsStateWithLifecycle()
    val editorState by editor.uiState.collectAsStateWithLifecycle()
    var confirmLogout by remember(workspaceOwner) { mutableStateOf(false) }
    var pendingDiscard by remember(workspaceOwner) { mutableStateOf<(() -> Unit)?>(null) }
    val busy = editorState.isSaving || editorState.savedEvent != null || detailState.isMutating || listState.isDeletingHistory || profileState.isSaving || profileState.passwordChanged
    val invalidSession = listState.isSessionInvalid || detailState.isSessionInvalid || editorState.isSessionInvalid || dashboardState.isSessionInvalid || profileState.isSessionInvalid

    LaunchedEffect(invalidSession, loading) { if (invalidSession && !loading) onSessionInvalidated() }
    LaunchedEffect(editorState.savedEvent) { editorState.savedEvent?.let { navigator.showSaved(it, onNavigate) } }
    LaunchedEffect(detailState.listRefreshRequired) {
        if (detailState.listRefreshRequired) {
            navigator.consumeDetailRefresh()
            dashboard.refresh()
        }
    }
    LaunchedEffect(destination, workspaceOwner) {
        events.setHistoryMode(destination == WorkspaceDestinationEnum.HISTORY)
        if (destination == WorkspaceDestinationEnum.PROFILE) profile.refresh()
        if (destination == WorkspaceDestinationEnum.DASHBOARD) dashboard.refresh()
        if (destination == WorkspaceDestinationEnum.CREATE_EVENT && !editor.uiState.value.isOpen) {
            navigator.navigate(destination, onNavigate)
        }
    }
    val requestDiscard: (() -> Unit) -> Unit = { action ->
        if (!navigator.isMutationInProgress && !profile.uiState.value.isSaving && !profile.uiState.value.passwordChanged) {
            if (navigator.requiresDiscardConfirmation) pendingDiscard = action else action()
        }
    }
    val requestNavigation: (WorkspaceDestinationEnum) -> Unit = { route ->
        requestDiscard { navigator.navigate(route, onNavigate) }
    }
    if (confirmLogout) {
        LogoutConfirmationDialog(
            onDismiss = { confirmLogout = false },
            onConfirm = { confirmLogout = false; if (!navigator.isMutationInProgress && !profile.uiState.value.isSaving && !profile.uiState.value.passwordChanged) onLogout() },
            enabled = !loading && !busy,
        )
    }
    pendingDiscard?.let { action ->
        EventDiscardDialog(
            onDiscard = { pendingDiscard = null; action() },
            onDismiss = { pendingDiscard = null },
        )
    }
    Surface(modifier = Modifier.fillMaxSize(), color = MaterialTheme.colorScheme.background) {
        Row {
            WorkspaceSidebar(destination, requestNavigation, { confirmLogout = true }, loading || busy, navigationEnabled = !busy)
            WorkspaceContent(
                destination = destination,
                onNavigate = requestNavigation,
                settingsContent = settingsContent,
                context = context,
                modifier = Modifier.weight(SportMateDimension.EQUAL_PANEL_WEIGHT),
                profileContent = {
                    ProfileScreen(profileState, context, profile::refresh, profile::submitPassword, { confirmLogout = true })
                },
                dashboardContent = {
                    DashboardScreen(
                        state = dashboardState,
                        sports = listState.sports,
                        onRefresh = dashboard::refresh,
                        onNavigate = requestNavigation,
                        onOpenEvent = { event ->
                            requestNavigation(WorkspaceDestinationEnum.EVENTS)
                            navigator.openDetail(event)
                        },
                    )
                },
                eventsContent = { modifier ->
                    EventsRoute(
                        list = listState,
                        detail = detailState,
                        editor = editorState,
                        onListAction = events::onAction,
                        onDetailAction = detail::onAction,
                        onEditorAction = { editor.onAction(it, events.uiState.value.sports) },
                        onOpenEvent = navigator::openDetail,
                        onCreate = { requestNavigation(WorkspaceDestinationEnum.CREATE_EVENT) },
                        onEdit = navigator::edit,
                        onBackFromDetail = navigator::backFromDetail,
                        onBackFromEditor = { requestDiscard { navigator.backFromEditor(onNavigate) } },
                        modifier = modifier,
                    )
                },
            )
        }
    }
}
