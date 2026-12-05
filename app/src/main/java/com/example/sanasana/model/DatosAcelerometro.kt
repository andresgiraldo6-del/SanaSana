package com.example.sanasana.model

import kotlin.math.sqrt

data class DatosAcelerometro(
    val x: Float = 0f,
    val y: Float = 0f,
    val z: Float = 0f
) {
    val magnitud: Float
        get() = sqrt(x * x + y * y + z * z)
}