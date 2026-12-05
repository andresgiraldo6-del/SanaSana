
package com.example.sanasana.view

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.sanasana.data.local.PacienteEntity
import com.example.sanasana.viewmodel.PacientesViewModel

@Composable
fun PacientesScreen(
    viewModel: PacientesViewModel = viewModel()
) {

    val pacientes by viewModel.pacientes.collectAsStateWithLifecycle()

    var nombre by rememberSaveable { mutableStateOf("") }
    var edad by rememberSaveable { mutableStateOf("") }
    var documento by rememberSaveable { mutableStateOf("") }

    var mensaje by rememberSaveable { mutableStateOf("") }

    var registrando by remember { mutableStateOf(false) }

    var pacientePorEliminar by remember {
        mutableStateOf<PacienteEntity?>(null)
    }

    LazyColumn(
        modifier = Modifier.fillMaxSize(),
        contentPadding = PaddingValues(20.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {

        item {

            Text(
                text = "Gestión de pacientes",
                style = MaterialTheme.typography.headlineMedium
            )

            Spacer(modifier = Modifier.height(8.dp))

            Text("Registrar nuevo paciente")
        }

        item {

            OutlinedTextField(
                value = nombre,
                onValueChange = { nombre = it },
                label = { Text("Nombre completo") },
                modifier = Modifier.fillMaxWidth(),
                singleLine = true
            )
        }

        item {

            OutlinedTextField(
                value = edad,
                onValueChange = {
                    edad = it.filter { caracter ->
                        caracter.isDigit()
                    }.take(3)
                },
                label = { Text("Edad") },
                keyboardOptions = KeyboardOptions(
                    keyboardType = KeyboardType.Number
                ),
                modifier = Modifier.fillMaxWidth(),
                singleLine = true
            )
        }

        item {

            OutlinedTextField(
                value = documento,
                onValueChange = {
                    documento = it.filter { caracter ->
                        caracter.isDigit()
                    }
                },
                label = { Text("Documento") },
                keyboardOptions = KeyboardOptions(
                    keyboardType = KeyboardType.Number
                ),
                modifier = Modifier.fillMaxWidth(),
                singleLine = true
            )
        }

        item {

            Button(
                onClick = {

                    registrando = true

                    viewModel.registrarPaciente(
                        nombre,
                        edad,
                        documento
                    ) { exito, respuesta ->

                        mensaje = respuesta
                        registrando = false

                        if (exito) {
                            nombre = ""
                            edad = ""
                            documento = ""
                        }
                    }
                },
                enabled = !registrando,
                modifier = Modifier.fillMaxWidth()
            ) {
                Text("Registrar paciente")
            }
        }

        if (mensaje.isNotEmpty()) {

            item {
                Text(
                    text = mensaje,
                    color = MaterialTheme.colorScheme.primary
                )
            }
        }

        item {

            HorizontalDivider()

            Spacer(modifier = Modifier.height(12.dp))

            Text(
                text = "Pacientes registrados (${pacientes.size})",
                style = MaterialTheme.typography.titleLarge
            )
        }

        if (pacientes.isEmpty()) {

            item {
                Text("Todavía no hay pacientes registrados.")
            }
        }

        items(
            items = pacientes,
            key = { it.id }
        ) { paciente ->

            TarjetaPaciente(
                paciente = paciente,
                alEliminar = {
                    pacientePorEliminar = paciente
                }
            )
        }
    }

    pacientePorEliminar?.let { paciente ->

        AlertDialog(
            onDismissRequest = {
                pacientePorEliminar = null
            },

            title = {
                Text("Eliminar paciente")
            },

            text = {
                Text("¿Deseas eliminar a ${paciente.nombre}?")
            },

            confirmButton = {

                TextButton(
                    onClick = {

                        viewModel.eliminarPaciente(paciente) {
                            mensaje = it
                        }

                        pacientePorEliminar = null
                    }
                ) {
                    Text(
                        text = "Eliminar",
                        color = MaterialTheme.colorScheme.error
                    )
                }
            },

            dismissButton = {

                TextButton(
                    onClick = {
                        pacientePorEliminar = null
                    }
                ) {
                    Text("Cancelar")
                }
            }
        )
    }
}

@Composable
private fun TarjetaPaciente(
    paciente: PacienteEntity,
    alEliminar: () -> Unit
) {

    Card(
        modifier = Modifier.fillMaxWidth(),
        elevation = CardDefaults.cardElevation(
            defaultElevation = 2.dp
        )
    ) {

        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {

            Column(
                modifier = Modifier.weight(1f)
            ) {

                Text(
                    text = paciente.nombre,
                    style = MaterialTheme.typography.titleMedium
                )

                Text("Edad: ${paciente.edad} años")

                Text("Documento: ${paciente.documento}")
            }

            TextButton(
                onClick = alEliminar
            ) {
                Text(
                    text = "Eliminar",
                    color = MaterialTheme.colorScheme.error
                )
            }
        }
    }
}
