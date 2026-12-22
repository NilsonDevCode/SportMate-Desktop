package com.sportmate.desktop.ui.event

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.widthIn
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.style.TextOverflow
import com.sportmate.desktop.core.component.SportMateTextField
import com.sportmate.desktop.core.theme.SportMateDimension
import com.sportmate.desktop.generated.resources.Res
import com.sportmate.desktop.generated.resources.events_option_empty
import com.sportmate.desktop.generated.resources.events_option_search
import java.text.Normalizer
import java.util.Locale
import org.jetbrains.compose.resources.stringResource

private val COMBINING_MARKS = Regex("\\p{M}+")

@Composable
internal fun <T> EventFilterSelector(
    label: String,
    selectedLabel: String,
    options: List<EventFilterOption<T>>,
    onSelect: (T) -> Unit,
    modifier: Modifier = Modifier,
    enabled: Boolean = true,
    searchable: Boolean = false,
) {
    var expanded by remember { mutableStateOf(false) }
    var search by remember { mutableStateOf("") }
    val matches = remember(options, search) { matchingOptions(options, search) }
    Column(modifier = modifier, verticalArrangement = Arrangement.spacedBy(SportMateDimension.spacingExtraSmall)) {
        Text(label, style = MaterialTheme.typography.labelMedium)
        Box {
            OutlinedButton(
                onClick = { search = ""; expanded = true },
                enabled = enabled,
                modifier = Modifier.fillMaxWidth().heightIn(min = SportMateDimension.actionHeight),
                shape = MaterialTheme.shapes.medium,
            ) {
                Text(selectedLabel, maxLines = 1, overflow = TextOverflow.Ellipsis)
            }
            DropdownMenu(
                expanded = expanded && enabled,
                onDismissRequest = { expanded = false; search = "" },
                modifier = Modifier.widthIn(min = SportMateDimension.eventFilterMenuMinWidth)
                    .heightIn(max = SportMateDimension.eventFilterMenuMaxHeight),
            ) {
                if (searchable) {
                    SportMateTextField(
                        value = search,
                        onValueChange = { search = it },
                        label = stringResource(Res.string.events_option_search),
                        modifier = Modifier.fillMaxWidth().padding(SportMateDimension.spacingSmall),
                    )
                }
                if (matches.isEmpty()) {
                    DropdownMenuItem(
                        text = { Text(stringResource(Res.string.events_option_empty)) },
                        onClick = {},
                        enabled = false,
                    )
                }
                matches.forEach { option ->
                    DropdownMenuItem(
                        text = { Text(option.label) },
                        onClick = { expanded = false; search = ""; onSelect(option.value) },
                    )
                }
            }
        }
    }
}

private fun normalizeSearch(value: String): String =
    Normalizer.normalize(value.trim(), Normalizer.Form.NFD)
        .replace(COMBINING_MARKS, "")
        .lowercase(Locale.ROOT)

private fun <T> matchingOptions(options: List<EventFilterOption<T>>, query: String): List<EventFilterOption<T>> {
    val normalized = normalizeSearch(query)
    return if (normalized.isEmpty()) options else options.filter { option ->
        option.searchTerms.any { normalizeSearch(it).contains(normalized) }
    }
}
