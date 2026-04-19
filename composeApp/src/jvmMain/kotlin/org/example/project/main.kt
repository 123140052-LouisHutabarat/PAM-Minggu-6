package org.example.project

import androidx.compose.ui.window.Window
import androidx.compose.ui.window.application
import org.example.project.UI.App

fun main() = application {
    Window(
        onCloseRequest = ::exitApplication,
        title = "Minggu 6 PAM",
    ) {
        App()
    }
}