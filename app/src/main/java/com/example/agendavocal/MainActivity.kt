package com.example.agendavocal

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.example.agendavocal.ui.AgendaScreen
import com.example.agendavocal.ui.theme.AgendaVocalTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            AgendaVocalTheme {
                AgendaScreen()
            }
        }
    }
}
