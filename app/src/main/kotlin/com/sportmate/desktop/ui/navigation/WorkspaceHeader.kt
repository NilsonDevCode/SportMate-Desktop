package com.sportmate.desktop.ui.navigation

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import com.sportmate.desktop.core.theme.SportMateDimension
import org.jetbrains.compose.resources.stringResource
import com.sportmate.desktop.generated.resources.Res
import com.sportmate.desktop.generated.resources.scope_municipality
import com.sportmate.desktop.generated.resources.scope_locality

@Composable
internal fun WorkspaceHeader(destination: WorkspaceDestinationEnum, context: com.sportmate.desktop.domain.model.MunicipalContextBo) {
    Surface(color = MaterialTheme.colorScheme.surface) {
        Row(
            modifier = Modifier.fillMaxWidth().padding(SportMateDimension.spacingLarge),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically,
        ) {
            Text(stringResource(destination.label), style = MaterialTheme.typography.titleLarge)
            val scope = if (context.managementScope == com.sportmate.desktop.domain.model.MunicipalManagementScopeEnum.MUNICIPALITY) stringResource(Res.string.scope_municipality) else stringResource(Res.string.scope_locality, context.assignedLocality?.name.orEmpty())
            androidx.compose.foundation.layout.Column(horizontalAlignment = Alignment.End) {
                Text(context.municipalityName, style = MaterialTheme.typography.titleMedium)
                Text(scope, style = MaterialTheme.typography.labelMedium)
            }
        }
    }
}
