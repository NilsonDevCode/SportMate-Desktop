package com.sportmate.desktop.core.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable

@Composable
internal fun SportMateTheme(
    darkTheme: Boolean,
    content: @Composable () -> Unit,
) {
    MaterialTheme(
        colorScheme = if (darkTheme) SportMateDarkColors else SportMateLightColors,
        shapes = SportMateShapes,
        typography = sportMateTypography(),
        content = content,
    )
}
