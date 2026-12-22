package com.sportmate.desktop.ui.event

import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import com.sportmate.desktop.core.component.SportMatePanel
import com.sportmate.desktop.generated.resources.Res
import com.sportmate.desktop.generated.resources.events_empty_description
import com.sportmate.desktop.generated.resources.events_empty_page
import com.sportmate.desktop.generated.resources.events_empty_title
import org.jetbrains.compose.resources.stringResource

@Composable
internal fun EventsEmptyPanel(filteredPage: Boolean) {
    SportMatePanel(modifier = Modifier.fillMaxWidth()) {
        Text(stringResource(Res.string.events_empty_title), style = MaterialTheme.typography.titleLarge)
        Text(stringResource(if (filteredPage) Res.string.events_empty_page else Res.string.events_empty_description))
    }
}
