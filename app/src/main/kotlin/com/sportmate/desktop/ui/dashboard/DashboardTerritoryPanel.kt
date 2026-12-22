package com.sportmate.desktop.ui.dashboard

import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import com.sportmate.desktop.core.component.SportMatePanel
import com.sportmate.desktop.domain.model.MunicipalContextBo
import com.sportmate.desktop.domain.model.MunicipalManagementScopeEnum
import com.sportmate.desktop.generated.resources.Res
import com.sportmate.desktop.generated.resources.dashboard_scope_locality
import com.sportmate.desktop.generated.resources.dashboard_scope_municipality
import com.sportmate.desktop.generated.resources.dashboard_territory
import com.sportmate.desktop.generated.resources.dashboard_territory_location
import org.jetbrains.compose.resources.stringResource

@Composable
internal fun DashboardTerritoryPanel(context: MunicipalContextBo) {
    SportMatePanel(modifier = Modifier.fillMaxWidth()) {
        Text(stringResource(Res.string.dashboard_territory), style = MaterialTheme.typography.titleLarge)
        Text(stringResource(Res.string.dashboard_territory_location, context.municipalityName, context.provinceName))
        Text(
            if (context.managementScope == MunicipalManagementScopeEnum.MUNICIPALITY) {
                stringResource(Res.string.dashboard_scope_municipality)
            } else {
                stringResource(Res.string.dashboard_scope_locality, context.assignedLocality?.name.orEmpty())
            },
            style = MaterialTheme.typography.bodyMedium,
        )
    }
}
