package com.sportmate.desktop.ui.foundation

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import com.sportmate.desktop.core.component.SportMateBadgeToneEnum
import com.sportmate.desktop.core.component.SportMatePanel
import com.sportmate.desktop.core.component.SportMateStatusBadge
import com.sportmate.desktop.core.component.SportMateTextField
import com.sportmate.desktop.core.theme.SportMateDimension
import org.jetbrains.compose.resources.stringResource
import com.sportmate.desktop.generated.resources.Res
import com.sportmate.desktop.generated.resources.design_controls_description
import com.sportmate.desktop.generated.resources.design_controls_title
import com.sportmate.desktop.generated.resources.design_field_label
import com.sportmate.desktop.generated.resources.design_field_value
import com.sportmate.desktop.generated.resources.design_status_cancelled
import com.sportmate.desktop.generated.resources.design_status_confirmed
import com.sportmate.desktop.generated.resources.design_status_pending
import com.sportmate.desktop.generated.resources.design_status_published
import com.sportmate.desktop.generated.resources.ic_sm_activity

@OptIn(ExperimentalLayoutApi::class)
@Composable
internal fun FoundationControlPanel(modifier: Modifier = Modifier) {
    SportMatePanel(modifier = modifier) {
        Text(text = stringResource(Res.string.design_controls_title), style = MaterialTheme.typography.titleLarge)
        Text(text = stringResource(Res.string.design_controls_description), style = MaterialTheme.typography.bodyMedium)
        SportMateTextField(
            value = stringResource(Res.string.design_field_value),
            onValueChange = {},
            label = stringResource(Res.string.design_field_label),
            modifier = Modifier.fillMaxWidth(),
            leadingIcon = Res.drawable.ic_sm_activity,
            readOnly = true,
        )
        FlowRow(
            horizontalArrangement = Arrangement.spacedBy(SportMateDimension.spacingSmall),
            verticalArrangement = Arrangement.spacedBy(SportMateDimension.spacingSmall),
        ) {
            SportMateStatusBadge(stringResource(Res.string.design_status_published), SportMateBadgeToneEnum.NEUTRAL)
            SportMateStatusBadge(stringResource(Res.string.design_status_confirmed), SportMateBadgeToneEnum.SUCCESS)
            SportMateStatusBadge(stringResource(Res.string.design_status_pending), SportMateBadgeToneEnum.WARNING)
            SportMateStatusBadge(stringResource(Res.string.design_status_cancelled), SportMateBadgeToneEnum.ERROR)
        }
    }
}
