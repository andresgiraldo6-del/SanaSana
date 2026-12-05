
package com.example.sanasana.navigation

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.StrokeJoin
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.navigation.compose.*
import com.example.sanasana.R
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

        containerColor = MaterialTheme.colorScheme.background,

        topBar = {

            CenterAlignedTopAppBar(

                title = {

                    Row(
                        verticalAlignment = Alignment.CenterVertically
                    ) {

                        Image(
                            painter = painterResource(
                                id = R.drawable.sanasana_logo
                            ),
                            contentDescription = "Logo SanaSana",
                            modifier = Modifier.size(58.dp)
                        )

                        Column {

                            Text(
                                text = "SanaSana",
                                fontSize = 24.sp,
                                fontWeight = FontWeight.Bold
                            )

                            Text(
                                text = "Cuídese pues.",
                                fontSize = 12.sp
                            )
                        }
                    }
                },

                colors = TopAppBarDefaults
                    .centerAlignedTopAppBarColors(
                        containerColor =
                            MaterialTheme.colorScheme.primary,
                        titleContentColor =
                            MaterialTheme.colorScheme.onPrimary
                    )
            )
        },

        bottomBar = {

            NavigationBar(
                containerColor =
                    MaterialTheme.colorScheme.surface
            ) {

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
                            IconoNavegacion(pantalla)
                        },

                        label = {
                            Text(pantalla.titulo)
                        },

                        colors = NavigationBarItemDefaults.colors(

                            selectedIconColor =
                                MaterialTheme.colorScheme.primary,

                            selectedTextColor =
                                MaterialTheme.colorScheme.primary,

                            indicatorColor =
                                MaterialTheme.colorScheme
                                    .primaryContainer,

                            unselectedIconColor =
                                MaterialTheme.colorScheme
                                    .onSurfaceVariant,

                            unselectedTextColor =
                                MaterialTheme.colorScheme
                                    .onSurfaceVariant
                        )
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

@Composable
private fun IconoNavegacion(pantalla: Pantalla) {

    val color = LocalContentColor.current

    Canvas(
        modifier = Modifier.size(25.dp)
    ) {

        val w = size.width
        val h = size.height

        val trazo = Stroke(
            width = 2.dp.toPx(),
            cap = StrokeCap.Round,
            join = StrokeJoin.Round
        )

        when (pantalla) {

            Pantalla.Monitoreo -> {

                val pulso = Path().apply {
                    moveTo(w * 0.04f, h * 0.52f)
                    lineTo(w * 0.24f, h * 0.52f)
                    lineTo(w * 0.37f, h * 0.18f)
                    lineTo(w * 0.55f, h * 0.82f)
                    lineTo(w * 0.70f, h * 0.35f)
                    lineTo(w * 0.82f, h * 0.52f)
                    lineTo(w * 0.96f, h * 0.52f)
                }

                drawPath(
                    path = pulso,
                    color = color,
                    style = trazo
                )
            }

            Pantalla.Pacientes -> {

                drawCircle(
                    color = color,
                    radius = w * 0.16f,
                    center = Offset(w * 0.5f, h * 0.26f),
                    style = trazo
                )

                val cuerpo = Path().apply {
                    moveTo(w * 0.15f, h * 0.86f)

                    cubicTo(
                        w * 0.15f, h * 0.42f,
                        w * 0.85f, h * 0.42f,
                        w * 0.85f, h * 0.86f
                    )

                    close()
                }

                drawPath(
                    path = cuerpo,
                    color = color,
                    style = trazo
                )
            }

            Pantalla.Reportes -> {

                drawCircle(
                    color = color,
                    radius = w * 0.42f,
                    style = trazo
                )

                drawOval(
                    color = color,
                    topLeft = Offset(w * 0.29f, h * 0.08f),
                    size = androidx.compose.ui.geometry.Size(
                        w * 0.42f,
                        h * 0.84f
                    ),
                    style = trazo
                )

                drawLine(
                    color = color,
                    start = Offset(w * 0.08f, h * 0.5f),
                    end = Offset(w * 0.92f, h * 0.5f),
                    strokeWidth = 2.dp.toPx()
                )
            }
        }
    }
}
