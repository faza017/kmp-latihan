package com.example.laporkampus

import androidx.compose.ui.unit.dp
import androidx.compose.ui.window.Window
import androidx.compose.ui.window.application
import androidx.compose.ui.window.rememberWindowState

fun main() = application {
    Window(
        onCloseRequest = ::exitApplication,
        title = "LaporKampusKMP - M Faza Prasetyo",
        state = rememberWindowState(width = 520.dp, height = 740.dp),
    ) {
        App()
    }
}
