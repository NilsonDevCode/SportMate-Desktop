package com.sportmate.desktop.core.theme

import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.ui.graphics.Color

internal val SportMateLime = Color(0xFFC4F044)
internal val SportMateObsidian = Color(0xFF101820)
internal val SportMateForest = Color(0xFF182E28)
internal val SportMatePorcelain = Color(0xFFF7F8F5)
internal val SportMateWhite = Color(0xFFFFFFFF)
internal val SportMateSlate = Color(0xFF64748B)
private val darkPanel = Color(0xFF19282C)

internal val SportMateLightColors = lightColorScheme(
    primary = Color(0xFF315800),
    onPrimary = SportMateWhite,
    primaryContainer = Color(0xFFD7F99D),
    onPrimaryContainer = Color(0xFF172B00),
    secondary = Color(0xFF315E4E),
    onSecondary = Color(0xFFFFFFFF),
    secondaryContainer = Color(0xFFCDEBDD),
    onSecondaryContainer = Color(0xFF0A3022),
    tertiary = Color(0xFF795300),
    onTertiary = Color(0xFFFFFFFF),
    tertiaryContainer = Color(0xFFFFE1A8),
    onTertiaryContainer = Color(0xFF302000),
    background = SportMatePorcelain,
    onBackground = Color(0xFF101820),
    surface = SportMateWhite,
    onSurface = Color(0xFF101820),
    surfaceVariant = Color(0xFFE3EAE5),
    onSurfaceVariant = Color(0xFF3F5150),
    surfaceContainerLow = Color(0xFFF2F5F1),
    surfaceContainer = Color(0xFFEAF0EA),
    surfaceContainerHigh = Color(0xFFDFE8E1),
    outline = Color(0xFF627473),
    outlineVariant = Color(0xFFC6D2CE),
    error = Color(0xFFB91C1C),
    onError = Color(0xFFFFFFFF),
    errorContainer = Color(0xFFFFDAD6),
    onErrorContainer = Color(0xFF710F13),
)

internal val SportMateDarkColors = darkColorScheme(
    primary = SportMateLime,
    onPrimary = SportMateObsidian,
    primaryContainer = Color(0xFF304A19),
    onPrimaryContainer = Color(0xFFE2FFAE),
    secondary = Color(0xFFA8CABB),
    onSecondary = Color(0xFF14352A),
    secondaryContainer = Color(0xFF203C34),
    onSecondaryContainer = Color(0xFFD0EDE1),
    tertiary = Color(0xFFFFD78B),
    onTertiary = Color(0xFF422B00),
    tertiaryContainer = Color(0xFF493500),
    onTertiaryContainer = Color(0xFFFFE3A6),
    background = SportMateObsidian,
    onBackground = Color(0xFFF7F8F5),
    surface = darkPanel,
    onSurface = Color(0xFFF7F8F5),
    surfaceVariant = Color(0xFF263A3B),
    onSurfaceVariant = Color(0xFFBCC9C8),
    surfaceContainerLow = Color(0xFF142024),
    surfaceContainer = darkPanel,
    surfaceContainerHigh = Color(0xFF223438),
    outline = Color(0xFF829493),
    outlineVariant = Color(0xFF405354),
    error = Color(0xFFFFB4AB),
    onError = Color(0xFF690005),
    errorContainer = Color(0xFF572021),
    onErrorContainer = Color(0xFFFFDAD6),
)
