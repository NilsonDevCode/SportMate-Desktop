package com.sportmate.desktop.ui.foundation

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import com.sportmate.desktop.core.component.SportMatePanel
import com.sportmate.desktop.core.component.ThemeToggleButton
import com.sportmate.desktop.domain.model.ThemePreferenceEnum
import org.jetbrains.compose.resources.stringResource
import com.sportmate.desktop.generated.resources.Res
import com.sportmate.desktop.generated.resources.design_appearance_title

@Composable
internal fun FoundationAppearancePanel(
    darkTheme: Boolean,
    onThemePreferenceChange: (ThemePreferenceEnum) -> Unit,
    modifier: Modifier = Modifier,
) {
    SportMatePanel(modifier = modifier) {
        Text(
            text = stringResource(Res.string.design_appearance_title),
            style = MaterialTheme.typography.titleLarge,
        )
        ThemeToggleButton(
            darkTheme = darkTheme,
            onThemePreferenceChange = onThemePreferenceChange,
        )
    }
}
