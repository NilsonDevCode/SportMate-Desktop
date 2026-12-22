package com.sportmate.desktop.core.theme

import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Shapes
import androidx.compose.ui.unit.dp

private val smallRadius = 8.dp
private val mediumRadius = 12.dp
private val largeRadius = 16.dp
private val extraLargeRadius = 24.dp

internal val SportMateShapes = Shapes(
    extraSmall = RoundedCornerShape(smallRadius),
    small = RoundedCornerShape(smallRadius),
    medium = RoundedCornerShape(mediumRadius),
    large = RoundedCornerShape(largeRadius),
    extraLarge = RoundedCornerShape(extraLargeRadius),
)
