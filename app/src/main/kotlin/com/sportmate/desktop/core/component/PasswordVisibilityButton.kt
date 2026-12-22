package com.sportmate.desktop.core.component

import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.runtime.Composable
import com.sportmate.desktop.generated.resources.Res
import com.sportmate.desktop.generated.resources.ic_password_visible
import com.sportmate.desktop.generated.resources.ic_password_hidden
import com.sportmate.desktop.generated.resources.password_hide
import com.sportmate.desktop.generated.resources.password_show
import org.jetbrains.compose.resources.painterResource
import org.jetbrains.compose.resources.stringResource

@Composable
internal fun PasswordVisibilityButton(visible: Boolean, enabled: Boolean, onToggle: () -> Unit) {
    IconButton(onClick = onToggle, enabled = enabled) {
        Icon(
            painter = painterResource(if (visible) Res.drawable.ic_password_hidden else Res.drawable.ic_password_visible),
            contentDescription = stringResource(if (visible) Res.string.password_hide else Res.string.password_show),
        )
    }
}
