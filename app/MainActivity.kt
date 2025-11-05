// Asegúrate de que este 'package' sea el tuyo
package com.example.calculadora

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.ui.Modifier

// --- IMPORTACIONES CLAVE ---
// 1. Importa tu TEMA (el nombre puede variar si cambiaste el proyecto)
import com.example.calculadora.ui.theme.CalculadoraTheme
// 2. ¡Importa la PANTALLA que acabamos de crear!
import com.example.calculadora.ui.theme.ImcScreen
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: android.os.Bundle?) {
        super.onCreate(savedInstanceState)


        setContent {

            CalculadoraTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {


                    ImcScreen()
                }
            }
        }
    }
}