
package com.example.sanasana.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.sanasana.data.remote.RetrofitClient
import com.example.sanasana.model.EstadoRed
import com.example.sanasana.model.NuevoReporte
import com.example.sanasana.model.Reporte
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class ReportesViewModel : ViewModel() {

    private val _estado =
        MutableStateFlow<EstadoRed>(EstadoRed.Cargando)

    val estado = _estado.asStateFlow()

    private var reportesRemotos = emptyList<Reporte>()

    private var reportesEnviados = emptyList<Reporte>()

    private val _titulo = MutableStateFlow("")
    val titulo = _titulo.asStateFlow()

    private val _descripcion = MutableStateFlow("")
    val descripcion = _descripcion.asStateFlow()

    init {
        cargarReportes()
    }

    fun actualizarTitulo(valor: String) {
        _titulo.value = valor
    }

    fun actualizarDescripcion(valor: String) {
        _descripcion.value = valor
    }

    fun cargarReportes() {

        _estado.value = EstadoRed.Cargando

        viewModelScope.launch {

            try {

                reportesRemotos =
                    RetrofitClient.api.obtenerReportes()

                _estado.value = EstadoRed.Exito(
                    reportes = reportesEnviados + reportesRemotos,
                    mensaje = "Reportes consultados correctamente."
                )

            } catch (e: CancellationException) {
                throw e
            } catch (e: Exception) {

                _estado.value = EstadoRed.Error(
                    "No se pudieron consultar los reportes. " +
                            "Verifica tu conexión a Internet."
                )
            }
        }
    }

    fun enviarReporte() {

        if (_estado.value is EstadoRed.Cargando) return

        val tituloActual = _titulo.value.trim()
        val descripcionActual = _descripcion.value.trim()

        if (tituloActual.isBlank() ||
            descripcionActual.isBlank()
        ) {
            return
        }

        _estado.value = EstadoRed.Cargando

        viewModelScope.launch {

            try {

                val nuevoReporte = NuevoReporte(
                    title = tituloActual,
                    body = descripcionActual
                )

                val respuesta =
                    RetrofitClient.api.enviarReporte(nuevoReporte)

                reportesEnviados =
                    listOf(respuesta) + reportesEnviados

                _titulo.value = ""
                _descripcion.value = ""

                _estado.value = EstadoRed.Exito(
                    reportes = reportesEnviados + reportesRemotos,
                    mensaje = "Reporte enviado correctamente. " +
                            "ID recibido: ${respuesta.id}"
                )

            } catch (e: CancellationException) {
                throw e
            } catch (e: Exception) {

                _estado.value = EstadoRed.Error(
                    "No se pudo enviar el reporte. " +
                            "Verifica tu conexión a Internet."
                )
            }
        }
    }
}
