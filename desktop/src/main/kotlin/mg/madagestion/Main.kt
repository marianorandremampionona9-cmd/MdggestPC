package mg.madagestion

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.painter.BitmapPainter
import androidx.compose.ui.input.key.Key
import androidx.compose.ui.input.key.KeyEventType
import androidx.compose.ui.input.key.isAltPressed
import androidx.compose.ui.input.key.key
import androidx.compose.ui.input.key.type
import androidx.compose.ui.res.loadImageBitmap
import androidx.compose.ui.res.useResource
import androidx.compose.ui.unit.DpSize
import androidx.compose.ui.unit.dp
import androidx.compose.ui.window.Window
import androidx.compose.ui.window.WindowPosition
import androidx.compose.ui.window.application
import androidx.compose.ui.window.rememberWindowState
import mg.madagestion.data.AppDatabase
import mg.madagestion.ui.AppViewModel
import mg.madagestion.ui.MadaGestionApp

fun main() {
    // Si la base ne s'ouvre pas, on l'affiche au lieu de fermer l'application sans explication.
    val started = runCatching { AppViewModel(AppDatabase.open()) }

    application {
        val vm = started.getOrNull()
        val icon = remember { runCatching { BitmapPainter(useResource("icon.png", ::loadImageBitmap)) }.getOrNull() }
        val state = rememberWindowState(size = DpSize(1280.dp, 820.dp), position = WindowPosition(androidx.compose.ui.Alignment.Center))

        Window(
            onCloseRequest = {
                vm?.close()
                exitApplication()
            },
            title = "${AppInfo.NAME} ${AppInfo.VERSION}",
            icon = icon,
            state = state,
            // Alt + flèche gauche : écran précédent
            onPreviewKeyEvent = { e ->
                if (vm != null && e.type == KeyEventType.KeyDown && e.isAltPressed && e.key == Key.DirectionLeft) {
                    vm.nav.pop()
                    true
                } else false
            }
        ) {
            if (vm != null) {
                MadaGestionApp(vm)
            } else {
                MaterialTheme {
                    Column(Modifier.padding(24.dp)) {
                        Text("Impossible d'ouvrir la base de données.")
                        Text(started.exceptionOrNull()?.stackTraceToString() ?: "")
                        Text("Dossier : ${AppDatabase.dataDir().absolutePath}")
                    }
                }
            }
        }
    }
}
