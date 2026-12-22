package com.sportmate.desktop.ui.eventdetail

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.platform.LocalUriHandler
import com.sportmate.desktop.core.component.SportMateSecondaryButton
import com.sportmate.desktop.domain.model.EventMapsUrlPolicy
import com.sportmate.desktop.generated.resources.Res
import com.sportmate.desktop.generated.resources.event_detail_maps_error
import com.sportmate.desktop.generated.resources.event_detail_open_maps
import org.jetbrains.compose.resources.stringResource

@Composable
internal fun EventMapsButton(mapsUrl: String) {
    val uri = remember(mapsUrl) { EventMapsUrlPolicy.validatedUri(mapsUrl) }
    val handler = LocalUriHandler.current
    var failed by remember(mapsUrl) { mutableStateOf(false) }
    SportMateSecondaryButton(
        text = stringResource(Res.string.event_detail_open_maps),
        onClick = { failed = runCatching { handler.openUri(requireNotNull(uri).toASCIIString()) }.isFailure },
        enabled = uri != null,
    )
    if (uri == null || failed) Text(stringResource(Res.string.event_detail_maps_error), color = MaterialTheme.colorScheme.error)
}
