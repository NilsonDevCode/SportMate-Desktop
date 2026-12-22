package com.sportmate.desktop.ui.eventeditor

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.material3.DatePicker
import androidx.compose.material3.DatePickerDialog
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.rememberDatePickerState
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
import com.sportmate.desktop.generated.resources.event_form_choose_date
import com.sportmate.desktop.generated.resources.event_form_date
import java.time.Instant
import java.time.LocalDate
import java.time.ZoneOffset
import java.time.format.DateTimeFormatter
import java.time.format.FormatStyle
import org.jetbrains.compose.resources.stringResource

@OptIn(ExperimentalMaterial3Api::class)
@Composable
internal fun EventEditorDateField(value: LocalDate?, enabled: Boolean, onSelect: (LocalDate) -> Unit, modifier: Modifier = Modifier) {
    var showPicker by remember { mutableStateOf(false) }
    Column(modifier = modifier, verticalArrangement = Arrangement.spacedBy(SportMateDimension.spacingExtraSmall)) {
        Text(stringResource(Res.string.event_form_date), style = MaterialTheme.typography.labelMedium)
        SportMateSecondaryButton(
            text = value?.format(DateTimeFormatter.ofLocalizedDate(FormatStyle.MEDIUM))
                ?: stringResource(Res.string.event_form_choose_date),
            onClick = { showPicker = true },
            modifier = Modifier.fillMaxWidth(),
            enabled = enabled,
        )
    }
    if (showPicker && enabled) {
        val pickerState = rememberDatePickerState(initialSelectedDateMillis = value?.atStartOfDay()?.toInstant(ZoneOffset.UTC)?.toEpochMilli())
        DatePickerDialog(
            onDismissRequest = { showPicker = false },
            confirmButton = {
                TextButton(
                    onClick = {
                        val selected = requireNotNull(pickerState.selectedDateMillis)
                        onSelect(Instant.ofEpochMilli(selected).atOffset(ZoneOffset.UTC).toLocalDate())
                        showPicker = false
                    },
                    enabled = pickerState.selectedDateMillis != null,
                ) { Text(stringResource(Res.string.event_form_accept)) }
            },
            dismissButton = {
                TextButton(onClick = { showPicker = false }) { Text(stringResource(Res.string.event_form_back)) }
            },
        ) {
            DatePicker(state = pickerState)
        }
    }
}
