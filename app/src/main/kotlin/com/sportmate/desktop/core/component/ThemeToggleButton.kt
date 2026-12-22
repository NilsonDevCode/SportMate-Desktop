package com.sportmate.desktop.core.component

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import com.sportmate.desktop.domain.model.ThemePreferenceEnum
import org.jetbrains.compose.resources.stringResource
import com.sportmate.desktop.generated.resources.Res
import com.sportmate.desktop.generated.resources.design_dark_action
import com.sportmate.desktop.generated.resources.design_light_action

@Composable
internal fun ThemeToggleButton(
    darkTheme: Boolean,
    onThemePreferenceChange: (ThemePreferenceEnum) -> Unit,
    modifier: Modifier = Modifier,
) {
    val nextPreference = if (darkTheme) ThemePreferenceEnum.LIGHT else ThemePreferenceEnum.DARK
    val label = if (darkTheme) Res.string.design_light_action else Res.string.design_dark_action

    SportMatePrimaryButton(
        text = stringResource(label),
        onClick = { onThemePreferenceChange(nextPreference) },
        modifier = modifier,
    )
}
