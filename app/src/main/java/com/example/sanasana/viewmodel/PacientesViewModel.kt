
package com.example.sanasana.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.sanasana.data.local.PacienteEntity
import com.example.sanasana.data.local.SanaSanaDatabase
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

class PacientesViewModel(
    application: Application
) : AndroidViewModel(application) {

    private val dao = SanaSanaDatabase
        .obtenerBaseDatos(application)
        .pacienteDao()

    val pacientes = dao.obtenerPacientes()
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5000),
            initialValue = emptyList()
        )

    fun registrarPaciente(
        nombre: String,
        edad: String,
        documento: String,
        resultado: (Boolean, String) -> Unit
    ) {

        val edadNumerica = edad.toIntOrNull()

        if (nombre.isBlank() ||
            edadNumerica == null ||
            edadNumerica !in 0..120 ||
            documento.isBlank() ||
            !documento.all { it.isDigit() }
        ) {
            resultado(false, "Verifica los datos ingresados.")
            return
        }

        viewModelScope.launch {

            try {

                val paciente = PacienteEntity(
                    nombre = nombre.trim(),
                    edad = edadNumerica,
                    documento = documento.trim()
                )

                val id = dao.insertar(paciente)

                if (id == -1L) {
                    resultado(false, "El documento ya está registrado.")
                } else {
                    resultado(true, "Paciente registrado correctamente.")
                }

            } catch (e: CancellationException) {
                throw e
            } catch (e: Exception) {
                resultado(false, "No se pudo registrar el paciente.")
            }
        }
    }

    fun eliminarPaciente(
        paciente: PacienteEntity,
        resultado: (String) -> Unit
    ) {

        viewModelScope.launch {

            try {
                dao.eliminar(paciente)
                resultado("Paciente eliminado correctamente.")

            } catch (e: CancellationException) {
                throw e
            } catch (e: Exception) {
                resultado("No se pudo eliminar el paciente.")
            }
        }
    }
}
