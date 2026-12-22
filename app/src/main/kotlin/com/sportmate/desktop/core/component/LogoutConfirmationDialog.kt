package com.sportmate.desktop.core.component

import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import com.sportmate.desktop.generated.resources.Res
import com.sportmate.desktop.generated.resources.logout_cancel
import com.sportmate.desktop.generated.resources.logout_confirmation_message
import com.sportmate.desktop.generated.resources.logout_confirmation_title
import com.sportmate.desktop.generated.resources.mfa_logout
import org.jetbrains.compose.resources.stringResource

@Composable
internal fun LogoutConfirmationDialog(onDismiss: () -> Unit, onConfirm: () -> Unit, enabled: Boolean = true) {
    AlertDialog(
        onDismissRequest = onDismiss,
        title = { Text(stringResource(Res.string.logout_confirmation_title)) },
        text = { Text(stringResource(Res.string.logout_confirmation_message)) },
        dismissButton = { TextButton(onClick = onDismiss) { Text(stringResource(Res.string.logout_cancel)) } },
        confirmButton = { TextButton(onClick = onConfirm, enabled = enabled) { Text(stringResource(Res.string.mfa_logout)) } },
    )
}
