package com.sportmate.desktop.ui.eventeditor

import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import com.sportmate.desktop.core.component.SportMatePanel
import com.sportmate.desktop.domain.model.EventDraftIssueEnum
import com.sportmate.desktop.generated.resources.Res
import com.sportmate.desktop.generated.resources.event_validation_heading
import org.jetbrains.compose.resources.stringResource

@Composable
internal fun EventEditorValidationPanel(issues: Set<EventDraftIssueEnum>) {
    if (issues.isEmpty()) return
    SportMatePanel(modifier = Modifier.fillMaxWidth()) {
        Text(stringResource(Res.string.event_validation_heading), style = MaterialTheme.typography.titleLarge, color = MaterialTheme.colorScheme.error)
        issues.forEach { Text(eventDraftIssueText(it), color = MaterialTheme.colorScheme.error) }
    }
}
