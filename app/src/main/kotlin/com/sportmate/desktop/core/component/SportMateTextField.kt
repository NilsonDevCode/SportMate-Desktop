package com.sportmate.desktop.core.component

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import org.jetbrains.compose.resources.DrawableResource

@Composable
internal fun SportMateTextField(
    value: String,
    onValueChange: (String) -> Unit,
    label: String,
    modifier: Modifier = Modifier,
    leadingIcon: DrawableResource? = null,
    readOnly: Boolean = false,
    enabled: Boolean = true,
    isError: Boolean = false,
) {
    OutlinedTextField(
        value = value,
        onValueChange = onValueChange,
        modifier = modifier,
        label = { Text(label) },
        leadingIcon = if (leadingIcon == null) null else {
            { SportMateIcon(resource = leadingIcon) }
        },
        readOnly = readOnly,
        enabled = enabled,
        isError = isError,
        singleLine = true,
        shape = MaterialTheme.shapes.medium,
    )
}
