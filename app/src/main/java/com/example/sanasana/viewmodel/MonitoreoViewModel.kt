package com.example.sanasana.viewmodel

import androidx.lifecycle.ViewModel
import com.example.sanasana.model.DatosAcelerometro
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow

class MonitoreoViewModel : ViewModel() {

    private val _datos = MutableStateFlow(DatosAcelerometro())
    val datos = _datos.asStateFlow()

    private val _sensorActivo = MutableStateFlow(false)
    val sensorActivo = _sensorActivo.asStateFlow()

    fun actualizarDatos(x: Float, y: Float, z: Float) {
        _datos.value = DatosAcelerometro(x, y, z)
    }

    fun cambiarEstadoSensor(activo: Boolean) {
        _sensorActivo.value = activo
    }
}