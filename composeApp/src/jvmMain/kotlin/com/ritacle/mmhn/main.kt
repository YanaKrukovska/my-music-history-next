package com.ritacle.mmhn

import androidx.compose.ui.window.Window
import androidx.compose.ui.window.application

fun main() = application {
    Window(
        onCloseRequest = ::exitApplication,
        title = "my-music-history-next",
    ) {
        App()
    }
}