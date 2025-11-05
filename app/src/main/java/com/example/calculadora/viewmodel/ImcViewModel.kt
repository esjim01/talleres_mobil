
package com.example.calculadora.viewmodel


import androidx.compose.runtime.State
import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.ViewModel
import com.example.calculadora.model.ImcResult
class ImcViewModel : ViewModel() {

    // --- PESO ---
    private val _peso = mutableStateOf("")
    val peso: State<String> = _peso // La "ventana" de solo lectura

    // --- ALTURA ---
    private val _altura = mutableStateOf("")
    val altura: State<String> = _altura

    // --- RESULTADO ---

    private val _resultado = mutableStateOf(ImcResult()) // Empieza con un plato vacío
    val resultado: State<ImcResult> = _resultado

    // --- MANEJO DE ERRORES ---

    private val _errorMensaje = mutableStateOf("")
    val errorMensaje: State<String> = _errorMensaje


    // Estas son las funciones que la pantalla (la Vista) llamará.

    fun onPesoChanged(nuevoPeso: String) {
        _peso.value = nuevoPeso
        // Si el usuario empieza a escribir, borramos el error
        if (_errorMensaje.value.isNotEmpty()) {
            _errorMensaje.value = ""
        }
    }


    fun onAlturaChanged(nuevaAltura: String) {
        _altura.value = nuevaAltura
        // Si el usuario empieza a escribir, borramos el error
        if (_errorMensaje.value.isNotEmpty()) {
            _errorMensaje.value = ""
        }
    }

    fun limpiarCampos() {
        _peso.value = ""
        _altura.value = ""
        _resultado.value = ImcResult()
        _errorMensaje.value = ""
    }

    fun calcularImc() {

        _errorMensaje.value = ""


        val pesoStr = _peso.value
        val alturaStr = _altura.value


        if (pesoStr.isBlank() || alturaStr.isBlank()) {
            _errorMensaje.value = "Los campos no pueden estar vacíos"
            return
        }

        val pesoKg = pesoStr.toDoubleOrNull()
        val alturaCm = alturaStr.toDoubleOrNull()


        if (pesoKg == null || alturaCm == null || pesoKg <= 0 || alturaCm <= 0) {
            _errorMensaje.value = "Valores inválidos. Ingrese solo números positivos."
            return
        }

        val alturaM = alturaCm / 100.0

        val imc = pesoKg / (alturaM * alturaM)
        val clasificacion: String
        val color: Long

        when {
            imc < 18.5 -> {
                clasificacion = "Bajo peso"
                color = 0xFFBBDEFB // Azul claro
            }
            imc < 25.0 -> { // 18.5 a 24.9
                clasificacion = "Peso normal"
                color = 0xFFC8E6C9 // Verde claro
            }
            imc < 30.0 -> { // 25.0 a 29.9
                clasificacion = "Sobrepeso"
                color = 0xFFFFF9C4 // Amarillo claro
            }
            else -> { // 30.0 o más
                clasificacion = "Obesidad"
                color = 0xFFFFCDD2 // Rojo claro
            }
        }

        _resultado.value = ImcResult(
            imc = imc,
            clasificacion = clasificacion,
            color = color
        )
    }
}