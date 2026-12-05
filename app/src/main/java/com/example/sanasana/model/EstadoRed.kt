package com.example.sanasana.model

sealed interface EstadoRed {

    data object Cargando : EstadoRed

    data class Exito(
        val reportes: List<Reporte>,
        val mensaje: String = ""
    ) : EstadoRed

    data class Error(
        val mensaje: String
    ) : EstadoRed
}