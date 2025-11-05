package com.example.calculadora.model


data class ImcResult(
    // 1. Un compartimento para el número del IMC (ej: 24.5)
    val imc: Double = 0.0,

    // 2. Un compartimento para el texto (ej: "Peso Normal")
    val clasificacion: String = "",

    // 3. Un compartimento para el color (ej: 0xFFC8E6C9, que es verde)

    val color: Long = 0xFFFFFFFF
)