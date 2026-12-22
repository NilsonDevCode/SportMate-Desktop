package com.sportmate.desktop.ui.foundation

import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import com.sportmate.desktop.domain.model.ThemePreferenceEnum

@Composable
internal fun FoundationScreen(
    darkTheme: Boolean,
    onThemePreferenceChange: (ThemePreferenceEnum) -> Unit,
) {
    Surface(
        modifier = Modifier.fillMaxSize(),
        color = MaterialTheme.colorScheme.background,
        contentColor = MaterialTheme.colorScheme.onBackground,
    ) {
        FoundationContent(
            darkTheme = darkTheme,
            onThemePreferenceChange = onThemePreferenceChange,
        )
    }
}
