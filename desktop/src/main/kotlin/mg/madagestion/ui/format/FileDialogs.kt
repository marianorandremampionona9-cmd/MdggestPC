package mg.madagestion.ui.format

import java.awt.FileDialog
import java.awt.Frame
import java.io.File

/** Boîtes de dialogue de fichiers natives de Windows. À appeler depuis l'interface. */
object FileDialogs {

    /**
     * Demande où enregistrer un fichier. Renvoie null si l'utilisateur annule.
     * L'extension est ajoutée si l'utilisateur l'a oubliée.
     */
    fun save(title: String, defaultName: String, extension: String? = null): File? {
        val dialog = FileDialog(null as Frame?, title, FileDialog.SAVE)
        dialog.file = defaultName
        dialog.isVisible = true
        val name = dialog.file ?: return null
        val dir = dialog.directory ?: return null
        val finalName = if (extension != null && !name.endsWith(".$extension", ignoreCase = true)) "$name.$extension" else name
        return File(dir, finalName)
    }
}
