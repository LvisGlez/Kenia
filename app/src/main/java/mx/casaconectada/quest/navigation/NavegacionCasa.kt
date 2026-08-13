/**
 * Feature: feature/navegacion
 * Sistema de navegacion entre pantallas circulares
 */
package mx.casaconectada.quest.navigation

import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Modifier
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import mx.casaconectada.quest.data.recordarEstadoCasa
import mx.casaconectada.quest.ui.screens.ControlLuzScreen
import mx.casaconectada.quest.ui.screens.CuartosScreen
import mx.casaconectada.quest.ui.screens.DetalleCuartoScreen
import mx.casaconectada.quest.ui.screens.EscenasScreen
import mx.casaconectada.quest.ui.screens.InicioScreen
import mx.casaconectada.quest.ui.screens.TermostatoScreen

private const val DURACION_TRANSICION_MS = 300

/**
 * Grafo completo de la app.
 *
 * El estado se crea aqui, por encima del NavHost, para que sobreviva a los
 * cambios de pantalla. Las transiciones son solo fundidos de 300 ms: en un visor
 * los desplazamientos laterales se sienten mareadores.
 */
@Composable
fun NavegacionCasa(modifier: Modifier = Modifier) {
    val navController = rememberNavController()
    val estado = recordarEstadoCasa()

    NavHost(
        navController = navController,
        startDestination = Rutas.INICIO,
        modifier = modifier,
        enterTransition = { fadeIn(animationSpec = tween(DURACION_TRANSICION_MS)) },
        exitTransition = { fadeOut(animationSpec = tween(DURACION_TRANSICION_MS)) },
        popEnterTransition = { fadeIn(animationSpec = tween(DURACION_TRANSICION_MS)) },
        popExitTransition = { fadeOut(animationSpec = tween(DURACION_TRANSICION_MS)) }
    ) {
        composable(Rutas.INICIO) {
            InicioScreen(
                estado = estado,
                onIrACuartos = { navController.navigate(Rutas.CUARTOS) },
                onIrAEscenas = { navController.navigate(Rutas.ESCENAS) },
                onIrATermostato = { navController.navigate(Rutas.TERMOSTATO) }
            )
        }

        composable(Rutas.CUARTOS) {
            CuartosScreen(
                estado = estado,
                onAbrirCuarto = { indice -> navController.navigate(Rutas.detalleCuarto(indice)) },
                onRegresar = { navController.popBackStack() }
            )
        }

        composable(
            route = Rutas.DETALLE_CUARTO,
            arguments = listOf(navArgument(Rutas.ARG_CUARTO) { type = NavType.IntType })
        ) { entrada ->
            val indiceCuarto = entrada.arguments?.getInt(Rutas.ARG_CUARTO) ?: 0
            val cuarto = estado.cuartoEn(indiceCuarto)

            if (cuarto == null) {
                LaunchedEffect(indiceCuarto) { navController.popBackStack() }
            } else {
                DetalleCuartoScreen(
                    cuarto = cuarto,
                    onAlternarDispositivo = { indiceDispositivo ->
                        estado.alternarDispositivo(indiceCuarto, indiceDispositivo)
                    },
                    onAbrirControlLuz = { indiceDispositivo ->
                        navController.navigate(Rutas.controlLuz(indiceCuarto, indiceDispositivo))
                    },
                    onRegresar = { navController.popBackStack() }
                )
            }
        }

        composable(
            route = Rutas.CONTROL_LUZ,
            arguments = listOf(
                navArgument(Rutas.ARG_CUARTO) { type = NavType.IntType },
                navArgument(Rutas.ARG_DISPOSITIVO) { type = NavType.IntType }
            )
        ) { entrada ->
            val indiceCuarto = entrada.arguments?.getInt(Rutas.ARG_CUARTO) ?: 0
            val indiceDispositivo = entrada.arguments?.getInt(Rutas.ARG_DISPOSITIVO) ?: 0
            val dispositivo = estado.dispositivoEn(indiceCuarto, indiceDispositivo)

            if (dispositivo == null) {
                LaunchedEffect(indiceCuarto, indiceDispositivo) { navController.popBackStack() }
            } else {
                ControlLuzScreen(
                    dispositivo = dispositivo,
                    onCambiarBrillo = { brillo ->
                        estado.cambiarBrillo(indiceCuarto, indiceDispositivo, brillo)
                    },
                    onCambiarColor = { color ->
                        estado.cambiarColor(indiceCuarto, indiceDispositivo, color)
                    },
                    onAlternar = { estado.alternarDispositivo(indiceCuarto, indiceDispositivo) },
                    onRegresar = { navController.popBackStack() }
                )
            }
        }

        composable(Rutas.ESCENAS) {
            EscenasScreen(
                estado = estado,
                onRegresar = { navController.popBackStack() }
            )
        }

        composable(Rutas.TERMOSTATO) {
            TermostatoScreen(
                estado = estado,
                onRegresar = { navController.popBackStack() }
            )
        }
    }
}
