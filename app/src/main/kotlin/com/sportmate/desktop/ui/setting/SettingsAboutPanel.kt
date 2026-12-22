package com.sportmate.desktop.ui.setting

import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import com.sportmate.desktop.core.component.SportMateLogo
import com.sportmate.desktop.core.component.SportMatePanel
import com.sportmate.desktop.core.constant.ApplicationVersion
import com.sportmate.desktop.generated.resources.Res
import com.sportmate.desktop.generated.resources.settings_about
import com.sportmate.desktop.generated.resources.settings_app_description
import com.sportmate.desktop.generated.resources.settings_app_name
import com.sportmate.desktop.generated.resources.settings_version
import com.sportmate.desktop.generated.resources.settings_version_unknown
import org.jetbrains.compose.resources.stringResource

@Composable
internal fun SettingsAboutPanel(darkTheme: Boolean) {
    SportMatePanel(Modifier.fillMaxWidth()) {
        Text(stringResource(Res.string.settings_about), style = MaterialTheme.typography.titleLarge)
        SportMateLogo(darkTheme)
        Text(stringResource(Res.string.settings_app_name), style = MaterialTheme.typography.titleMedium)
        val version = ApplicationVersion.value ?: stringResource(Res.string.settings_version_unknown)
        Text(stringResource(Res.string.settings_version, version), style = MaterialTheme.typography.bodyMedium)
        Text(stringResource(Res.string.settings_app_description), style = MaterialTheme.typography.bodyMedium)
    }
}
