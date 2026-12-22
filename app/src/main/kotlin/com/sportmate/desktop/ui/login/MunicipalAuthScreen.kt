package com.sportmate.desktop.ui.login

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.sportmate.desktop.core.component.SportMateLogo
import com.sportmate.desktop.core.component.ThemeToggleButton
import com.sportmate.desktop.core.theme.SportMateDimension
import com.sportmate.desktop.domain.model.ThemePreferenceEnum
import com.sportmate.desktop.generated.resources.Res
import com.sportmate.desktop.generated.resources.auth_subtitle
import org.jetbrains.compose.resources.stringResource

private val authMaxWidth = 440.dp

@Composable
internal fun MunicipalAuthScreen(
    viewModel: MunicipalAuthViewModel,
    darkTheme: Boolean,
    onThemePreferenceChange: (ThemePreferenceEnum) -> Unit,
) {
    val state by viewModel.uiState.collectAsStateWithLifecycle()
    Surface(modifier = Modifier.fillMaxSize(), color = MaterialTheme.colorScheme.background) {
        Box(modifier = Modifier.fillMaxSize().padding(SportMateDimension.spacingLarge), contentAlignment = Alignment.Center) {
            Column(
                modifier = Modifier.widthIn(max = authMaxWidth).verticalScroll(rememberScrollState()).padding(SportMateDimension.spacingLarge),
                verticalArrangement = Arrangement.spacedBy(SportMateDimension.spacingLarge),
            ) {
                SportMateLogo(darkTheme)
                Text(stringResource(Res.string.auth_subtitle), style = MaterialTheme.typography.bodyLarge)
                MunicipalAuthContent(state, viewModel::onEmail, viewModel::onPassword, viewModel::onConfirmation, viewModel::onCode, viewModel::submit, viewModel::reset)
                ThemeToggleButton(darkTheme, onThemePreferenceChange)
            }
        }
    }
}
