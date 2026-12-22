package com.sportmate.desktop.ui.eventeditor

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TimePicker
import androidx.compose.material3.rememberTimePickerState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import com.sportmate.desktop.core.component.SportMateSecondaryButton
import com.sportmate.desktop.core.theme.SportMateDimension
import com.sportmate.desktop.generated.resources.Res
import com.sportmate.desktop.generated.resources.event_form_accept
import com.sportmate.desktop.generated.resources.event_form_back
import com.sportmate.desktop.generated.resources.event_form_choose_time
import com.sportmate.desktop.generated.resources.event_form_time
import java.time.LocalTime
import java.time.format.DateTimeFormatter
import java.time.format.FormatStyle
import org.jetbrains.compose.resources.stringResource

@OptIn(ExperimentalMaterial3Api::class)
@Composable
internal fun EventEditorTimeField(value: LocalTime?, enabled: Boolean, onSelect: (LocalTime) -> Unit, modifier: Modifier = Modifier) {
    var showPicker by remember { mutableStateOf(false) }
    Column(modifier = modifier, verticalArrangement = Arrangement.spacedBy(SportMateDimension.spacingExtraSmall)) {
        Text(stringResource(Res.string.event_form_time), style = MaterialTheme.typography.labelMedium)
        SportMateSecondaryButton(
            text = value?.format(DateTimeFormatter.ofLocalizedTime(FormatStyle.SHORT))
                ?: stringResource(Res.string.event_form_choose_time),
            onClick = { showPicker = true },
            modifier = Modifier.fillMaxWidth(),
            enabled = enabled,
        )
    }
    if (showPicker && enabled) {
        val initial = value ?: LocalTime.NOON
        val pickerState = rememberTimePickerState(initialHour = initial.hour, initialMinute = initial.minute, is24Hour = true)
        AlertDialog(
            onDismissRequest = { showPicker = false },
            title = { Text(stringResource(Res.string.event_form_choose_time)) },
            text = { TimePicker(state = pickerState) },
            confirmButton = {
                TextButton(onClick = {
                    onSelect(LocalTime.of(pickerState.hour, pickerState.minute))
                    showPicker = false
                }) { Text(stringResource(Res.string.event_form_accept)) }
            },
            dismissButton = { TextButton(onClick = { showPicker = false }) { Text(stringResource(Res.string.event_form_back)) } },
        )
    }
}
