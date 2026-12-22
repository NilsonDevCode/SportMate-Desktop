package com.sportmate.desktop

import androidx.compose.ui.Alignment
import androidx.compose.ui.unit.DpSize
import androidx.compose.ui.unit.dp
import androidx.compose.ui.window.Window
import androidx.compose.ui.window.WindowPosition
import androidx.compose.ui.window.application
import androidx.compose.ui.window.rememberWindowState

private const val WINDOW_TITLE = "SportMate Municipal"
private val initialWindowSize = DpSize(1280.dp, 800.dp)

fun main() = application {
    val windowState = rememberWindowState(
        position = WindowPosition(Alignment.Center),
        size = initialWindowSize,
    )

    Window(
        onCloseRequest = ::exitApplication,
        state = windowState,
        title = WINDOW_TITLE,
    ) {
        App()
    }
}
