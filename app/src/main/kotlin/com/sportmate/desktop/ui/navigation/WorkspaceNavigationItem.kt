package com.sportmate.desktop.ui.navigation

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import com.sportmate.desktop.core.theme.SportMateDimension
import com.sportmate.desktop.core.theme.SportMateLime
import com.sportmate.desktop.core.theme.SportMateObsidian
import com.sportmate.desktop.core.theme.SportMatePorcelain
import org.jetbrains.compose.resources.painterResource
import org.jetbrains.compose.resources.stringResource

@Composable
internal fun WorkspaceNavigationItem(route: WorkspaceDestinationEnum, selected: Boolean, enabled: Boolean = true, onClick: () -> Unit) {
    Surface(
        onClick = onClick,
        enabled = enabled,
        modifier = Modifier.fillMaxWidth(),
        shape = MaterialTheme.shapes.medium,
        color = if (selected) SportMateLime else SportMateObsidian,
        contentColor = if (selected) SportMateObsidian else SportMatePorcelain,
    ) {
        Row(
            modifier = Modifier.padding(SportMateDimension.spacingMedium),
            horizontalArrangement = Arrangement.spacedBy(SportMateDimension.spacingSmall),
            verticalAlignment = Alignment.CenterVertically,
        ) {
            Icon(painterResource(route.icon), null, modifier = Modifier.size(SportMateDimension.iconSize))
            Text(stringResource(route.label), style = MaterialTheme.typography.labelLarge)
        }
    }
}
