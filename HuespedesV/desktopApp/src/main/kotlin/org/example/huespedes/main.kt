package org.example.huespedes

import androidx.compose.ui.Alignment
import androidx.compose.ui.unit.dp
import androidx.compose.ui.window.Window
import androidx.compose.ui.window.WindowPosition
import androidx.compose.ui.window.application
import androidx.compose.ui.window.rememberWindowState

fun main() = application {
    HuespedService.leerArchivo()
    Window(
        onCloseRequest = ::exitApplication,
        title = "GESTIÓN DE ALOJAMIENTO",
        state = rememberWindowState(
            width = 1080.dp,
            height = 768.dp,
            position = WindowPosition(Alignment.Center)
        )
    ) {
        VentanaPrincipal()
    }
}
