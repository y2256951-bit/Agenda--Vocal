package com.example.agendavocal

import android.content.Intent
import android.speech.RecognizerIntent
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.runtime.Composable
import androidx.compose.ui.platform.LocalContext
import java.util.Locale

@Composable
fun rememberVoiceLauncher(onResult: (String) -> Unit): () -> Unit {
    val launcher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.StartActivityForResult()
    ) { result ->
        if (result.resultCode == android.app.Activity.RESULT_OK) {
            val text = result.data
                ?.getStringArrayListExtra(RecognizerIntent.EXTRA_RESULTS)
                ?.firstOrNull()
            if (!text.isNullOrBlank()) onResult(text)
        }
    }

    val context = LocalContext.current
    return {
        val intent = Intent(RecognizerIntent.ACTION_RECOGNIZE_SPEECH).apply {
            // 1. Modèle de reconnaissance libre
            putExtra(
                RecognizerIntent.EXTRA_LANGUAGE_MODEL,
                RecognizerIntent.LANGUAGE_MODEL_FREE_FORM
            )
            // 2. Forcer le français avec le format standard (fr-FR)
            putExtra(RecognizerIntent.EXTRA_LANGUAGE, "fr-FR")
            
            // 3. TRÈS IMPORTANT : Empêcher le retour automatique à l'anglais
            putExtra(RecognizerIntent.EXTRA_ADDITIONAL_LANGUAGES, arrayOf<String>())
            
            // 4. Forcer l'utilisation du réseau pour une meilleure reconnaissance
            putExtra(RecognizerIntent.EXTRA_PREFER_OFFLINE, false)
            
            putExtra(RecognizerIntent.EXTRA_PROMPT, "Dictez votre rendez-vous...")
        }
        try {
            launcher.launch(intent)
        } catch (e: Exception) {
            android.widget.Toast.makeText(
                context,
                "Reconnaissance vocale non disponible",
                android.widget.Toast.LENGTH_SHORT
            ).show()
        }
    }
}
