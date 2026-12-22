package com.sportmate.desktop.ui.foundation

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import com.sportmate.desktop.core.theme.SportMateDimension
import com.sportmate.desktop.domain.model.ThemePreferenceEnum

@Composable
internal fun FoundationComponentGallery(
    darkTheme: Boolean,
    onThemePreferenceChange: (ThemePreferenceEnum) -> Unit,
) {
    BoxWithConstraints(modifier = Modifier.fillMaxWidth()) {
        if (maxWidth >= SportMateDimension.wideLayoutBreakpoint) {
            Row(horizontalArrangement = Arrangement.spacedBy(SportMateDimension.spacingMedium)) {
                FoundationAppearancePanel(darkTheme, onThemePreferenceChange, Modifier.weight(SportMateDimension.EQUAL_PANEL_WEIGHT))
                FoundationControlPanel(Modifier.weight(SportMateDimension.EQUAL_PANEL_WEIGHT))
            }
        } else {
            Column(verticalArrangement = Arrangement.spacedBy(SportMateDimension.spacingMedium)) {
                FoundationAppearancePanel(darkTheme, onThemePreferenceChange, Modifier.fillMaxWidth())
                FoundationControlPanel(Modifier.fillMaxWidth())
            }
        }
    }
}
