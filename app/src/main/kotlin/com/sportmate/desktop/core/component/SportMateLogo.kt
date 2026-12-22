package com.sportmate.desktop.core.component

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.width
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.Dp
import com.sportmate.desktop.core.theme.SportMateDimension
import org.jetbrains.compose.resources.painterResource
import com.sportmate.desktop.generated.resources.Res
import com.sportmate.desktop.generated.resources.ic_logo_lime
import com.sportmate.desktop.generated.resources.ic_logo_obsidian

@Composable
internal fun SportMateLogo(
    darkTheme: Boolean,
    modifier: Modifier = Modifier,
    width: Dp = SportMateDimension.brandLogoWidth,
) {
    val logo = if (darkTheme) Res.drawable.ic_logo_lime else Res.drawable.ic_logo_obsidian

    Image(
        painter = painterResource(logo),
        contentDescription = null,
        modifier = modifier.width(width),
    )
}
