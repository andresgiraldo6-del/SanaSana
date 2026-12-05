package com.example.sanasana.model

data class Reporte(
    val userId: Int,
    val id: Int,
    val title: String,
    val body: String
)

data class NuevoReporte(
    val userId: Int = 1,
    val title: String,
    val body: String
)