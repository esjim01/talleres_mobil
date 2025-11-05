package com.example.calculadora.ui

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.calculadora.viewmodel.ImcViewModel
import java.text.DecimalFormat

@Composable
fun ImcScreen(viewModel: ImcViewModel ) {

    val peso by viewModel.peso
    val altura by viewModel.altura
    val resultado by viewModel.resultado
    val errorMensaje by viewModel.errorMensaje


    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {


        Text(
            text = "CALCULADORA DE IMC",
            fontSize = 24.sp,
            modifier = Modifier.padding(bottom = 24.dp)
        )

        OutlinedTextField(
            value = peso,
            onValueChange = viewModel::onPesoChanged,
            label = { Text("Peso (kg)") },
            placeholder = { Text("Ingrese su peso") },
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number), // Teclado numérico
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(16.dp)) // Un espacio en blanco


        OutlinedTextField(
            value = altura,
            onValueChange = viewModel::onAlturaChanged,
            label = { Text("Altura (cm)") },
            placeholder = { Text("Ingrese su altura") },
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(24.dp))


        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceEvenly // Reparte el espacio
        ) {

            Button(
                onClick = { viewModel.calcularImc() }, // Llama a la función 'calcularImc' de la Cocina
                modifier = Modifier.weight(1f) // Ocupa la mitad del espacio
            ) {
                Text(text = "CALCULAR")
            }

            Spacer(modifier = Modifier.width(16.dp)) // Espacio entre botones

            // --- Botón Limpiar ---
            Button(
                onClick = { viewModel.limpiarCampos() }, // Llama a 'limpiarCampos'
                modifier = Modifier.weight(1f) // Ocupa la otra mitad
            ) {
                Text(text = "LIMPIAR")
            }
        }

        Spacer(modifier = Modifier.height(24.dp))

        // --- Manejo de Errores ---
        if (errorMensaje.isNotEmpty()) {
            Text(
                text = errorMensaje,
                color = Color.Red, // En color rojo para que destaque
                textAlign = TextAlign.Center,
                modifier = Modifier.fillMaxWidth()
            )
        }

        // --- Sección de Resultados ---

        // Solo se muestra si el IMC es mayor a 0
        if (resultado.imc > 0.0) {


            // Damos formato al número del IMC
            val imcFormateado = DecimalFormat("#.##").format(resultado.imc)

            Text(
                text = "Tu IMC es: $imcFormateado",
                fontSize = 20.sp,
                modifier = Modifier.padding(top = 16.dp)
            )

            Text(
                text = "Clasificación: ${resultado.clasificacion}",
                fontSize = 20.sp,
                modifier = Modifier
                    .padding(top = 8.dp)
                    .fillMaxWidth()
                    .background(Color(resultado.color)) // ¡Aquí aplicamos el color!
                    .padding(8.dp), // Un padding interno para que no pegue a los bordes
                textAlign = TextAlign.Center
            )
        }
    }
}


