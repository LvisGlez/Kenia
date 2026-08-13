/**
 * Feature: feature/modelos-datos
 * Modelos de datos y estado de la casa
 */
package mx.casaconectada.quest.data

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Place
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material.icons.filled.Refresh
import androidx.compose.material.icons.filled.ShoppingCart
import androidx.compose.material.icons.filled.Star
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector

/**
 * Tipos de dispositivo de la casa. Cada uno trae su icono del set basico de
 * Material Icons, que es el unico que viene incluido con Compose.
 */
enum class TipoDispositivo(val etiqueta: String, val icono: ImageVector) {
    LAMPARA("Lampara", Icons.Default.Star),
    TV("TV", Icons.Default.PlayArrow),
    VENTILADOR("Ventilador", Icons.Default.Refresh);

    /** Solo las lamparas tienen pantalla de brillo y color. */
    val tieneControlDeLuz: Boolean get() = this == LAMPARA

    /** Texto de estado con el genero que le toca a cada tipo. */
    fun estado(encendido: Boolean): String = when (this) {
        VENTILADOR -> if (encendido) "Encendido" else "Apagado"
        else -> if (encendido) "Encendida" else "Apagada"
    }
}

/**
 * Un dispositivo individual. Es inmutable: para cambiarlo se genera una copia
 * nueva desde [EstadoCasa], que es quien guarda el estado observable.
 *
 * @param brillo porcentaje de 0 a 100, solo relevante en lamparas.
 * @param colorIndice indice dentro de [ColoresDeLuz], solo relevante en lamparas.
 */
data class Dispositivo(
    val nombre: String,
    val tipo: TipoDispositivo,
    val encendido: Boolean = false,
    val brillo: Int = 70,
    val colorIndice: Int = 0
)

/** Un cuarto de la casa con su lista de dispositivos. */
data class Cuarto(
    val nombre: String,
    val icono: ImageVector,
    val dispositivos: List<Dispositivo>
) {
    /** Cuantos dispositivos estan encendidos ahora mismo. */
    val encendidos: Int get() = dispositivos.count { it.encendido }

    /** Subtitulo listo para la fila de la lista de cuartos. */
    val resumen: String
        get() = when (encendidos) {
            0 -> "Todo apagado"
            1 -> "1 encendido"
            else -> "$encendidos encendidos"
        }
}

/** Iconos disponibles para los cuartos del set basico. */
object IconosCuarto {
    val SALA = Icons.Default.Home
    val RECAMARA = Icons.Default.Person
    val COCINA = Icons.Default.ShoppingCart
    val BANO = Icons.Default.Place
}

/** Los cuatro colores seleccionables en la pantalla de control de luz. */
val ColoresDeLuz = listOf(
    Color(0xFFFFFFFF), // blanco frio
    Color(0xFFFFB300), // ambar calido
    Color(0xFF4FC3F7), // azul
    Color(0xFF66BB6A)  // verde
)

/** Modo de operacion del termostato. */
enum class ModoClima(val etiqueta: String) {
    FRIO("Frío"),
    CALOR("Calor"),
    AUTO("Auto")
}

/** Escenas predefinidas que cambian varios dispositivos a la vez. */
enum class Escena(val etiqueta: String, val confirmacion: String) {
    LLEGUE_A_CASA("Llegué a casa", "Bienvenido a casa"),
    BUENAS_NOCHES("Buenas noches", "Buenas noches"),
    MODO_PELICULA("Modo película", "Luces atenuadas"),
    SALI("Salí", "Todo apagado")
}
