package mg.madagestion.ui

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import mg.madagestion.ui.components.FormPage
import mg.madagestion.ui.theme.Muted

/** Écran provisoire des modules pas encore portés sur Windows. Disparaît au fil des étapes. */
@Composable
fun ComingSoonScreen(vm: AppViewModel, module: String, step: Int) {
    FormPage(module, if (vm.nav.atRoot) null else ({ vm.nav.pop() })) {
        Column(Modifier.fillMaxWidth().padding(top = 24.dp)) {
            Text("Ce module arrive à l'étape $step du portage.", color = Muted, fontSize = 14.sp)
            Text("Toutes les fonctions de la version Android seront reprises, étape par étape.", color = Muted, fontSize = 12.sp)
        }
    }
}
