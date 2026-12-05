package com.example.sanasana.data.local

import androidx.room.Entity
import androidx.room.Index
import androidx.room.PrimaryKey

@Entity(
    tableName = "pacientes",
    indices = [Index(value = ["documento"], unique = true)]
)
data class PacienteEntity(

    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,

    val nombre: String,
    val edad: Int,
    val documento: String
)