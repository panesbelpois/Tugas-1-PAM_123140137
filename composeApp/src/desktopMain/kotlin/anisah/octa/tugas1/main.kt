package anisah.octa.tugas1

import androidx.compose.ui.window.Window
import androidx.compose.ui.window.application

fun main() = application {
    Window(onCloseRequest = ::exitApplication, title = "Tugas 1 Anisah") {
        App()
    }
}