package com.sportmate.desktop.core.component

import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import com.sportmate.desktop.core.theme.SportMateDimension

@Composable
internal fun SportMateStatusBadge(
    text: String,
    tone: SportMateBadgeToneEnum,
    modifier: Modifier = Modifier,
) {
    val colors = MaterialTheme.colorScheme
    val (background, foreground) = when (tone) {
        SportMateBadgeToneEnum.NEUTRAL -> colors.surfaceVariant to colors.onSurfaceVariant
        SportMateBadgeToneEnum.SUCCESS -> colors.secondaryContainer to colors.onSecondaryContainer
        SportMateBadgeToneEnum.WARNING -> colors.tertiaryContainer to colors.onTertiaryContainer
        SportMateBadgeToneEnum.ERROR -> colors.errorContainer to colors.onErrorContainer
    }
    Surface(modifier = modifier, shape = CircleShape, color = background, contentColor = foreground) {
        Text(
            text = text,
            modifier = Modifier.padding(
                horizontal = SportMateDimension.badgeHorizontalPadding,
                vertical = SportMateDimension.badgeVerticalPadding,
            ),
            style = MaterialTheme.typography.labelMedium,
        )
    }
}
