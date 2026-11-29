package mg.madagestion

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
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
import mg.madagestion.data.BackupService
import mg.madagestion.ui.AppViewModel
import mg.madagestion.ui.MadaGestionApp
import mg.madagestion.ui.WelcomeScreen
import mg.madagestion.ui.format.FileDialogs

fun main() {
    // Pas encore de base = premier lancement : on propose de reprendre une sauvegarde avant de créer quoi que ce soit.
    val firstRun = !AppDatabase.defaultFile().exists()

    application {
        var vm by remember { mutableStateOf<AppViewModel?>(null) }
        var startError by remember { mutableStateOf<Throwable?>(null) }
        var welcome by remember { mutableStateOf(firstRun) }
        var welcomeMessage by remember { mutableStateOf<String?>(null) }

        fun start() {
            welcome = false
            runCatching { AppViewModel(AppDatabase.open()) }
                .onSuccess { vm = it }
                .onFailure { startError = it }
        }

        LaunchedEffect(Unit) { if (!firstRun) start() }

        val icon = remember { runCatching { BitmapPainter(useResource("icon.png", ::loadImageBitmap)) }.getOrNull() }
        val state = rememberWindowState(size = DpSize(1280.dp, 820.dp), position = WindowPosition(Alignment.Center))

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
                val current = vm
                if (current != null && e.type == KeyEventType.KeyDown && e.isAltPressed && e.key == Key.DirectionLeft) {
                    current.nav.pop()
                    true
                } else false
            }
        ) {
            val current = vm
            val error = startError
            when {
                current != null -> MadaGestionApp(current)
                welcome -> WelcomeScreen(
                    message = welcomeMessage,
                    onNew = { start() },
                    onRestore = {
                        val file = FileDialogs.open("Choisir une sauvegarde MadaGestion", listOf("db"))
                        if (file != null) {
                            val problem = BackupService.check(file)
                            if (problem != null) {
                                welcomeMessage = problem
                            } else {
                                try {
                                    BackupService.install(BackupService.stage(file))
                                    start()
                                } catch (e: Exception) {
                                    welcomeMessage = "Restauration impossible : ${e.message}"
                                }
                            }
                        }
                    }
                )
                error != null -> MaterialTheme {
                    // Si la base ne s'ouvre pas, on l'affiche au lieu de fermer l'application sans explication.
                    Column(Modifier.padding(24.dp)) {
                        Text("Impossible d'ouvrir la base de données.")
                        Text(error.stackTraceToString())
                        Text("Dossier : ${AppDatabase.dataDir().absolutePath}")
                    }
                }
                else -> MaterialTheme { Text("Chargement…", Modifier.padding(24.dp)) }
            }
        }
    }
}
