package com.example.sanasana.data.local

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import kotlinx.coroutines.flow.Flow

@Dao
interface PacienteDao {

    @Insert(onConflict = OnConflictStrategy.IGNORE)
    suspend fun insertar(paciente: PacienteEntity): Long

    @Query("SELECT * FROM pacientes ORDER BY id DESC")
    fun obtenerPacientes(): Flow<List<PacienteEntity>>

    @Delete
    suspend fun eliminar(paciente: PacienteEntity)
}