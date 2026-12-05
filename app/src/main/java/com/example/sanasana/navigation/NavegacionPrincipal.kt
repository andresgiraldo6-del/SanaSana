package com.example.sanasana.navigation

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.navigation.compose.*
import com.example.sanasana.view.MonitoreoScreen
import com.example.sanasana.view.PacientesScreen
import com.example.sanasana.view.ReportesScreen

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun NavegacionPrincipal() {

    val navController = rememberNavController()

    val pantallas = listOf(
        Pantalla.Monitoreo,
        Pantalla.Pacientes,
        Pantalla.Reportes
    )

    val backStackEntry by
    navController.currentBackStackEntryAsState()

    val rutaActual = backStackEntry?.destination?.route

    Scaffold(

        topBar = {
            CenterAlignedTopAppBar(
                title = {
                    Text("SanaSana")
                }
            )
        },

        bottomBar = {
            NavigationBar {
                pantallas.forEach { pantalla ->

                    NavigationBarItem(

                        selected = rutaActual == pantalla.ruta,

                        onClick = {
                            navController.navigate(pantalla.ruta) {

                                popUpTo(
                                    navController.graph
                                        .findStartDestination().id
                                ) {
                                    saveState = true
                                }

                                launchSingleTop = true
                                restoreState = true
                            }
                        },

                        icon = {
                            Text(pantalla.icono)
                        },

                        label = {
                            Text(pantalla.titulo)
                        }
                    )
                }
            }
        }

    ) { innerPadding ->

        NavHost(
            navController = navController,
            startDestination = Pantalla.Monitoreo.ruta,
            modifier = Modifier.padding(innerPadding)
        ) {

            composable(Pantalla.Monitoreo.ruta) {
                MonitoreoScreen()
            }

            composable(Pantalla.Pacientes.ruta) {
                PacientesScreen()
            }

            composable(Pantalla.Reportes.ruta) {
                ReportesScreen()
            }
        }
    }
}