
package com.example.sanasana.view

import android.content.Context
import android.hardware.Sensor
import android.hardware.SensorEvent
import android.hardware.SensorEventListener
import android.hardware.SensorManager
import android.util.Log
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.LifecycleEventObserver
import androidx.lifecycle.compose.LocalLifecycleOwner
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.sanasana.viewmodel.MonitoreoViewModel
import java.util.Locale

@Composable
fun MonitoreoScreen(
    viewModel: MonitoreoViewModel = viewModel()
) {

    val context = LocalContext.current
    val lifecycleOwner = LocalLifecycleOwner.current

    val datos by viewModel.datos.collectAsStateWithLifecycle()
    val sensorActivo by viewModel.sensorActivo.collectAsStateWithLifecycle()

    val sensorManager = remember(context) {
        context.getSystemService(Context.SENSOR_SERVICE) as SensorManager
    }

    val acelerometro = remember(sensorManager) {
        sensorManager.getDefaultSensor(Sensor.TYPE_ACCELEROMETER)
    }

    DisposableEffect(sensorManager, lifecycleOwner, viewModel) {

        var registrado = false

        val listener = object : SensorEventListener {

            override fun onSensorChanged(event: SensorEvent) {
                if (registrado &&
                    event.sensor.type == Sensor.TYPE_ACCELEROMETER
                ) {
                    viewModel.actualizarDatos(
                        event.values[0],
                        event.values[1],
                        event.values[2]
                    )
                }
            }

            override fun onAccuracyChanged(
                sensor: Sensor?,
                accuracy: Int
            ) {
                // No necesitamos modificar la precisión.
            }
        }

        fun activarSensor() {
            if (acelerometro != null && !registrado) {

                registrado = sensorManager.registerListener(
                    listener,
                    acelerometro,
                    SensorManager.SENSOR_DELAY_UI
                )

                viewModel.cambiarEstadoSensor(registrado)

                if (registrado) {
                    Log.d("SanaSanaSensor", "Sensor activado")
                }
            }
        }

        fun desactivarSensor() {
            if (registrado) {
                sensorManager.unregisterListener(listener)
                registrado = false

                Log.d("SanaSanaSensor", "Sensor liberado")
            }

            viewModel.cambiarEstadoSensor(false)
        }

        val observer = LifecycleEventObserver { _, event ->

            when (event) {
                Lifecycle.Event.ON_RESUME -> activarSensor()
                Lifecycle.Event.ON_PAUSE -> desactivarSensor()
                else -> Unit
            }
        }

        lifecycleOwner.lifecycle.addObserver(observer)

        if (lifecycleOwner.lifecycle.currentState
                .isAtLeast(Lifecycle.State.RESUMED)
        ) {
            activarSensor()
        }

        onDispose {
            lifecycleOwner.lifecycle.removeObserver(observer)
            desactivarSensor()
        }
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(20.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {

        Text(
            text = "Monitoreo físico",
            style = MaterialTheme.typography.headlineMedium
        )

        Text(
            text = "Lecturas del acelerómetro en tiempo real",
            style = MaterialTheme.typography.bodyMedium
        )

        Text(
            text = when {
                acelerometro == null -> "Sensor no disponible"
                sensorActivo -> "● Sensor activo"
                else -> "● Sensor inactivo"
            },
            color = if (sensorActivo) {
                Color(0xFF16803C)
            } else {
                MaterialTheme.colorScheme.error
            }
        )

        TarjetaAceleracion(
            eje = "Eje X",
            valor = datos.x,
            color = Color(0xFFD64545)
        )

        TarjetaAceleracion(
            eje = "Eje Y",
            valor = datos.y,
            color = Color(0xFF16803C)
        )

        TarjetaAceleracion(
            eje = "Eje Z",
            valor = datos.z,
            color = Color(0xFF3367D6)
        )

        Card(
            modifier = Modifier.fillMaxWidth(),
            colors = CardDefaults.cardColors(
                containerColor =
                    MaterialTheme.colorScheme.primaryContainer
            )
        ) {
            Column(
                modifier = Modifier.padding(20.dp)
            ) {
                Text(
                    text = "Magnitud total",
                    style = MaterialTheme.typography.titleMedium
                )

                Text(
                    text = "${formatear(datos.magnitud)} m/s²",
                    style = MaterialTheme.typography.headlineLarge
                )
            }
        }

        Text(
            text = "Mueve o inclina el dispositivo para observar los cambios.",
            style = MaterialTheme.typography.bodySmall
        )
    }
}

@Composable
private fun TarjetaAceleracion(
    eje: String,
    valor: Float,
    color: Color
) {

    Card(
        modifier = Modifier.fillMaxWidth(),
        elevation = CardDefaults.cardElevation(
            defaultElevation = 2.dp
        )
    ) {

        Column(
            modifier = Modifier.padding(20.dp)
        ) {

            Text(
                text = eje,
                color = color,
                style = MaterialTheme.typography.titleMedium
            )

            Spacer(modifier = Modifier.height(6.dp))

            Text(
                text = "${formatear(valor)} m/s²",
                style = MaterialTheme.typography.headlineMedium
            )
        }
    }
}

private fun formatear(valor: Float): String {
    return String.format(Locale.US, "%.2f", valor)
}
