package com.example.controlapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.ui.Modifier
import com.example.controlapp.navigator.NavigationHost
// No es necesario importar FirebaseApp para la inicialización automática

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        // La inicialización de Firebase es automática, por lo que la siguiente línea se elimina:
        // FirebaseApp.initializeApp(this)
        setContent {
            MaterialTheme {
                Surface(modifier = Modifier.fillMaxSize()) {
                    NavigationHost()
                } // <- PARÉNTESIS DE CIERRE AÑADIDO
            }
        }
    }
}
