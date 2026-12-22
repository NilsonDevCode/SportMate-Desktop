package com.sportmate.desktop.ui.setting

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import com.sportmate.desktop.core.component.SportMatePanel
import com.sportmate.desktop.core.component.ThemeToggleButton
import com.sportmate.desktop.domain.model.ThemePreferenceEnum
import org.jetbrains.compose.resources.stringResource
import com.sportmate.desktop.generated.resources.Res
import com.sportmate.desktop.generated.resources.design_appearance_title

@Composable
internal fun SettingsScreen(darkTheme: Boolean, onThemePreferenceChange: (ThemePreferenceEnum) -> Unit) {
    SportMatePanel {
        Text(stringResource(Res.string.design_appearance_title), style = MaterialTheme.typography.titleLarge)
        ThemeToggleButton(darkTheme, onThemePreferenceChange)
    }
}
