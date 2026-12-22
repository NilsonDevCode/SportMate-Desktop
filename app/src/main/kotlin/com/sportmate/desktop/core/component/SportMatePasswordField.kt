package com.sportmate.desktop.core.component

import androidx.compose.foundation.text.input.TextFieldState
import androidx.compose.foundation.text.input.TextObfuscationMode
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedSecureTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.remember
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.compose.runtime.rememberUpdatedState
import androidx.compose.runtime.snapshotFlow
import androidx.compose.ui.Modifier
import kotlinx.coroutines.flow.collect

@OptIn(ExperimentalMaterial3Api::class)
@Composable
internal fun SportMatePasswordField(
    value: String,
    onValueChange: (String) -> Unit,
    label: String,
    enabled: Boolean,
    modifier: Modifier = Modifier,
) {
    // The authentication flow clears passwords when it enters loading or changes stage.
    val state = remember(label, enabled) { TextFieldState(initialText = value) }
    var visible by remember(label, enabled) { mutableStateOf(false) }
    val callback = rememberUpdatedState(onValueChange)
    LaunchedEffect(state) {
        snapshotFlow { state.text.toString() }.collect { callback.value(it) }
    }
    OutlinedSecureTextField(
        state = state,
        label = { Text(label) },
        modifier = modifier,
        enabled = enabled,
        textObfuscationMode = if (visible && enabled) TextObfuscationMode.Visible else TextObfuscationMode.Hidden,
        trailingIcon = { PasswordVisibilityButton(visible, enabled) { visible = !visible } },
        shape = MaterialTheme.shapes.medium,
    )
}
