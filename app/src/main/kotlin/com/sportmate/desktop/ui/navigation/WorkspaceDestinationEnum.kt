package com.sportmate.desktop.ui.navigation

import org.jetbrains.compose.resources.DrawableResource
import org.jetbrains.compose.resources.StringResource
import com.sportmate.desktop.generated.resources.Res
import com.sportmate.desktop.generated.resources.ic_sm_activity
import com.sportmate.desktop.generated.resources.ic_sm_add
import com.sportmate.desktop.generated.resources.ic_sm_clock
import com.sportmate.desktop.generated.resources.ic_sm_home
import com.sportmate.desktop.generated.resources.ic_sm_profile
import com.sportmate.desktop.generated.resources.ic_sm_settings
import com.sportmate.desktop.generated.resources.nav_create_event
import com.sportmate.desktop.generated.resources.nav_dashboard
import com.sportmate.desktop.generated.resources.nav_events
import com.sportmate.desktop.generated.resources.nav_history
import com.sportmate.desktop.generated.resources.nav_profile
import com.sportmate.desktop.generated.resources.nav_settings

internal enum class WorkspaceDestinationEnum(val label: StringResource, val icon: DrawableResource) {
    DASHBOARD(Res.string.nav_dashboard, Res.drawable.ic_sm_home),
    EVENTS(Res.string.nav_events, Res.drawable.ic_sm_activity),
    CREATE_EVENT(Res.string.nav_create_event, Res.drawable.ic_sm_add),
    HISTORY(Res.string.nav_history, Res.drawable.ic_sm_clock),
    PROFILE(Res.string.nav_profile, Res.drawable.ic_sm_profile),
    SETTINGS(Res.string.nav_settings, Res.drawable.ic_sm_settings),
}
