/**
 * Feature: feature/navegacion
 * Sistema de navegacion entre pantallas circulares
 */
package mx.casaconectada.quest.navigation

/**
 * Rutas del NavHost.
 *
 * Los cuartos y dispositivos viajan como indices, no como nombres: los nombres
 * traen acentos y espacios, y ahorrarse el escapado de la URL es una cosa menos
 * que se puede romper.
 */
object Rutas {
    const val INICIO = "inicio"
    const val CUARTOS = "cuartos"
    const val ESCENAS = "escenas"
    const val TERMOSTATO = "termostato"

    const val ARG_CUARTO = "indiceCuarto"
    const val ARG_DISPOSITIVO = "indiceDispositivo"

    const val DETALLE_CUARTO = "detalle/{$ARG_CUARTO}"
    const val CONTROL_LUZ = "control/{$ARG_CUARTO}/{$ARG_DISPOSITIVO}"

    fun detalleCuarto(indiceCuarto: Int) = "detalle/$indiceCuarto"

    fun controlLuz(indiceCuarto: Int, indiceDispositivo: Int) =
        "control/$indiceCuarto/$indiceDispositivo"
}
