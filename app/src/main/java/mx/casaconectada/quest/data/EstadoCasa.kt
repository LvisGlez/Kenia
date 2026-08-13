/**
 * Feature: feature/modelos-datos
 * Modelos de datos y estado de la casa
 */
package mx.casaconectada.quest.data

import androidx.compose.runtime.Composable
import androidx.compose.runtime.Stable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue

/**
 * Todo el estado de la app vive aqui, en memoria y nada mas.
 *
 * Se crea una sola vez con [recordarEstadoCasa] por arriba del NavHost, asi que
 * sobrevive a los cambios de pantalla: apagar una lampara en el detalle de un
 * cuarto se ve reflejado al regresar a la lista.
 */
@Stable
class EstadoCasa {

    var cuartos by mutableStateOf(cuartosIniciales())
        private set

    var temperatura by mutableStateOf(TEMPERATURA_INICIAL)
        private set

    var modo by mutableStateOf(ModoClima.AUTO)
        private set

    /** Texto de confirmacion breve; la UI lo borra sola despues de un momento. */
    var mensaje by mutableStateOf<String?>(null)
        private set

    // --- Lecturas ---

    fun cuartoEn(indice: Int): Cuarto? = cuartos.getOrNull(indice)

    fun dispositivoEn(indiceCuarto: Int, indiceDispositivo: Int): Dispositivo? =
        cuartoEn(indiceCuarto)?.dispositivos?.getOrNull(indiceDispositivo)

    // --- Escrituras sobre un dispositivo ---

    fun alternarDispositivo(indiceCuarto: Int, indiceDispositivo: Int) {
        modificar(indiceCuarto, indiceDispositivo) { it.copy(encendido = !it.encendido) }
    }

    fun cambiarBrillo(indiceCuarto: Int, indiceDispositivo: Int, brillo: Int) {
        modificar(indiceCuarto, indiceDispositivo) {
            it.copy(brillo = brillo.coerceIn(0, 100), encendido = brillo > 0)
        }
    }

    fun cambiarColor(indiceCuarto: Int, indiceDispositivo: Int, colorIndice: Int) {
        modificar(indiceCuarto, indiceDispositivo) { it.copy(colorIndice = colorIndice) }
    }

    // --- Termostato ---

    fun subirTemperatura() {
        temperatura = (temperatura + 1).coerceAtMost(TEMPERATURA_MAXIMA)
    }

    fun bajarTemperatura() {
        temperatura = (temperatura - 1).coerceAtLeast(TEMPERATURA_MINIMA)
    }

    fun cambiarModo(nuevo: ModoClima) {
        modo = nuevo
    }

    // --- Escenas ---

    /** Aplica una escena: toca varios dispositivos y deja un mensaje de confirmacion. */
    fun aplicarEscena(escena: Escena) {
        when (escena) {
            Escena.LLEGUE_A_CASA -> {
                transformar { cuarto, d ->
                    when {
                        cuarto.nombre == "Sala" && d.nombre == "Lámpara principal" ->
                            d.copy(encendido = true, brillo = 80)

                        cuarto.nombre == "Cocina" && d.nombre == "Luz de la barra" ->
                            d.copy(encendido = true, brillo = 100)

                        d.tipo == TipoDispositivo.TV -> d.copy(encendido = false)
                        else -> d
                    }
                }
                temperatura = 22
                modo = ModoClima.AUTO
            }

            Escena.BUENAS_NOCHES -> {
                transformar { cuarto, d ->
                    when {
                        cuarto.nombre == "Recámara" && d.nombre == "Lámpara de noche" ->
                            d.copy(encendido = true, brillo = 20, colorIndice = 1)

                        else -> d.copy(encendido = false)
                    }
                }
                temperatura = 20
                modo = ModoClima.FRIO
            }

            Escena.MODO_PELICULA -> {
                transformar { cuarto, d ->
                    when {
                        cuarto.nombre != "Sala" -> d.copy(encendido = false)
                        d.tipo == TipoDispositivo.TV -> d.copy(encendido = true)
                        d.nombre == "Lámpara principal" -> d.copy(encendido = true, brillo = 15)
                        else -> d.copy(encendido = false)
                    }
                }
                temperatura = 21
                modo = ModoClima.AUTO
            }

            Escena.SALI -> {
                transformar { _, d -> d.copy(encendido = false) }
                temperatura = 18
                modo = ModoClima.AUTO
            }
        }
        mostrarMensaje(escena.confirmacion)
    }

    // --- Mensajes ---

    fun mostrarMensaje(texto: String) {
        mensaje = texto
    }

    fun ocultarMensaje() {
        mensaje = null
    }

    // --- Internas ---

    private fun modificar(
        indiceCuarto: Int,
        indiceDispositivo: Int,
        bloque: (Dispositivo) -> Dispositivo
    ) {
        val cuarto = cuartoEn(indiceCuarto) ?: return
        if (indiceDispositivo !in cuarto.dispositivos.indices) return
        val nuevosDispositivos = cuarto.dispositivos.mapIndexed { i, d ->
            if (i == indiceDispositivo) bloque(d) else d
        }
        cuartos = cuartos.mapIndexed { i, c ->
            if (i == indiceCuarto) c.copy(dispositivos = nuevosDispositivos) else c
        }
    }

    private fun transformar(bloque: (Cuarto, Dispositivo) -> Dispositivo) {
        cuartos = cuartos.map { cuarto ->
            cuarto.copy(dispositivos = cuarto.dispositivos.map { bloque(cuarto, it) })
        }
    }
}

/** Crea el estado una sola vez y lo conserva mientras la app este viva. */
@Composable
fun recordarEstadoCasa(): EstadoCasa = remember { EstadoCasa() }
