package com.sportmate.desktop.ui.foundation

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import com.sportmate.desktop.core.component.SportMateLogo
import com.sportmate.desktop.core.theme.SportMateDimension
import org.jetbrains.compose.resources.stringResource
import com.sportmate.desktop.generated.resources.Res
import com.sportmate.desktop.generated.resources.app_name
import com.sportmate.desktop.generated.resources.municipal_subtitle

@Composable
internal fun FoundationHeader(darkTheme: Boolean) {
    Row(
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(SportMateDimension.spacingMedium),
    ) {
        SportMateLogo(darkTheme = darkTheme, width = SportMateDimension.brandHeaderLogoWidth)
        Column(verticalArrangement = Arrangement.spacedBy(SportMateDimension.spacingExtraSmall)) {
            Text(text = stringResource(Res.string.app_name), style = MaterialTheme.typography.titleLarge)
            Text(
                text = stringResource(Res.string.municipal_subtitle),
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                style = MaterialTheme.typography.bodyMedium,
            )
        }
    }
}
