
package com.example.sanasana.view

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.sanasana.model.EstadoRed
import com.example.sanasana.model.Reporte
import com.example.sanasana.viewmodel.ReportesViewModel

@Composable
fun ReportesScreen(
    viewModel: ReportesViewModel = viewModel()
) {

    val estado by viewModel.estado.collectAsStateWithLifecycle()

    val titulo by viewModel.titulo.collectAsStateWithLifecycle()

    val descripcion by
    viewModel.descripcion.collectAsStateWithLifecycle()

    val cargando = estado is EstadoRed.Cargando

    LazyColumn(
        modifier = Modifier.fillMaxSize(),
        contentPadding = PaddingValues(20.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {

        item {

            Text(
                text = "Reportes en red",
                style = MaterialTheme.typography.headlineMedium
            )

            Spacer(modifier = Modifier.height(8.dp))

            Text("Consultar y enviar reportes mediante Internet")
        }

        item {

            OutlinedButton(
                onClick = {
                    viewModel.cargarReportes()
                },
                enabled = !cargando,
                modifier = Modifier.fillMaxWidth()
            ) {
                Text("Actualizar reportes")
            }
        }

        item {

            HorizontalDivider()

            Spacer(modifier = Modifier.height(12.dp))

            Text(
                text = "Nuevo reporte",
                style = MaterialTheme.typography.titleLarge
            )

            Text(
                text = "Utiliza únicamente datos ficticios de prueba.",
                style = MaterialTheme.typography.bodySmall
            )
        }

        item {

            OutlinedTextField(
                value = titulo,
                onValueChange = viewModel::actualizarTitulo,
                label = { Text("Título del reporte") },
                modifier = Modifier.fillMaxWidth(),
                enabled = !cargando,
                singleLine = true
            )
        }

        item {

            OutlinedTextField(
                value = descripcion,
                onValueChange = viewModel::actualizarDescripcion,
                label = { Text("Descripción") },
                modifier = Modifier.fillMaxWidth(),
                enabled = !cargando,
                minLines = 3,
                maxLines = 5
            )
        }

        item {

            Button(
                onClick = {
                    viewModel.enviarReporte()
                },
                enabled = !cargando &&
                        titulo.isNotBlank() &&
                        descripcion.isNotBlank(),
                modifier = Modifier.fillMaxWidth()
            ) {
                Text("Enviar reporte")
            }
        }

        item {
            HorizontalDivider()
        }

        when (val estadoActual = estado) {

            is EstadoRed.Cargando -> {

                item {

                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(24.dp),
                        horizontalAlignment =
                            Alignment.CenterHorizontally
                    ) {

                        CircularProgressIndicator()

                        Spacer(
                            modifier = Modifier.height(12.dp)
                        )

                        Text("Cargando información...")
                    }
                }
            }

            is EstadoRed.Exito -> {

                item {

                    Text(
                        text = estadoActual.mensaje,
                        color = MaterialTheme.colorScheme.primary
                    )

                    Spacer(modifier = Modifier.height(12.dp))

                    Text(
                        text = "Reportes disponibles " +
                                "(${estadoActual.reportes.size})",
                        style = MaterialTheme.typography.titleLarge
                    )
                }

                items(estadoActual.reportes) { reporte ->

                    TarjetaReporte(reporte)
                }
            }

            is EstadoRed.Error -> {

                item {

                    Card(
                        modifier = Modifier.fillMaxWidth(),
                        colors = CardDefaults.cardColors(
                            containerColor =
                                MaterialTheme.colorScheme.errorContainer
                        )
                    ) {

                        Column(
                            modifier = Modifier.padding(16.dp),
                            verticalArrangement =
                                Arrangement.spacedBy(8.dp)
                        ) {

                            Text(
                                text = "Error de conexión",
                                style =
                                    MaterialTheme.typography.titleMedium
                            )

                            Text(estadoActual.mensaje)

                            Button(
                                onClick = {
                                    viewModel.cargarReportes()
                                }
                            ) {
                                Text("Reintentar consulta")
                            }
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun TarjetaReporte(
    reporte: Reporte
) {

    Card(
        modifier = Modifier.fillMaxWidth(),
        elevation = CardDefaults.cardElevation(
            defaultElevation = 2.dp
        )
    ) {

        Column(
            modifier = Modifier.padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {

            Text(
                text = "Reporte #${reporte.id}",
                color = MaterialTheme.colorScheme.primary,
                style = MaterialTheme.typography.labelMedium
            )

            Text(
                text = reporte.title,
                style = MaterialTheme.typography.titleMedium
            )

            Text(
                text = reporte.body,
                style = MaterialTheme.typography.bodyMedium
            )
        }
    }
}
