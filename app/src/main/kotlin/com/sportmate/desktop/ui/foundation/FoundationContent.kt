package com.sportmate.desktop.ui.foundation

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import com.sportmate.desktop.core.component.SportMateBrandBanner
import com.sportmate.desktop.core.theme.SportMateDimension
import com.sportmate.desktop.domain.model.ThemePreferenceEnum
import org.jetbrains.compose.resources.stringResource
import com.sportmate.desktop.generated.resources.Res
import com.sportmate.desktop.generated.resources.design_preview_description
import com.sportmate.desktop.generated.resources.design_preview_title

@Composable
internal fun FoundationContent(
    darkTheme: Boolean,
    onThemePreferenceChange: (ThemePreferenceEnum) -> Unit,
) {
    Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.TopCenter) {
        Column(
            modifier = Modifier.widthIn(max = SportMateDimension.contentMaxWidth)
                .fillMaxWidth().verticalScroll(rememberScrollState()).padding(SportMateDimension.spacingLarge),
            verticalArrangement = Arrangement.spacedBy(SportMateDimension.spacingLarge),
        ) {
            FoundationHeader(darkTheme = darkTheme)
            SportMateBrandBanner(
                title = stringResource(Res.string.design_preview_title),
                description = stringResource(Res.string.design_preview_description),
            )
            FoundationComponentGallery(
                darkTheme = darkTheme,
                onThemePreferenceChange = onThemePreferenceChange,
            )
        }
    }
}
