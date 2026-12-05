package com.example.sanasana.navigation

sealed class Pantalla(
    val ruta: String,
    val titulo: String,
    val icono: String
) {
    data object Monitoreo : Pantalla(
        "monitoreo", "Monitoreo", "📈"
    )

    data object Pacientes : Pantalla(
        "pacientes", "Pacientes", "👤"
    )

    data object Reportes : Pantalla(
        "reportes", "Reportes", "🌐"
    )
}