/**
 * Feature: feature/modelos-datos
 * Modelos de datos y estado de la casa
 */
package mx.casaconectada.quest.data

/**
 * Datos de demostracion, escritos a mano. No hay backend ni base de datos:
 * esta lista es solo el punto de partida que [EstadoCasa] copia en memoria.
 */
fun cuartosIniciales(): List<Cuarto> = listOf(
    Cuarto(
        nombre = "Sala",
        icono = IconosCuarto.SALA,
        dispositivos = listOf(
            Dispositivo("Lámpara principal", TipoDispositivo.LAMPARA, encendido = true, brillo = 80),
            Dispositivo("Lámpara de piso", TipoDispositivo.LAMPARA, brillo = 45),
            Dispositivo("Tele de la sala", TipoDispositivo.TV)
        )
    ),
    Cuarto(
        nombre = "Recámara",
        icono = IconosCuarto.RECAMARA,
        dispositivos = listOf(
            Dispositivo("Lámpara de noche", TipoDispositivo.LAMPARA, brillo = 30, colorIndice = 1),
            Dispositivo("Ventilador de techo", TipoDispositivo.VENTILADOR)
        )
    ),
    Cuarto(
        nombre = "Cocina",
        icono = IconosCuarto.COCINA,
        dispositivos = listOf(
            Dispositivo("Luz de la barra", TipoDispositivo.LAMPARA, encendido = true, brillo = 100),
            Dispositivo("Tele de la cocina", TipoDispositivo.TV),
            Dispositivo("Extractor", TipoDispositivo.VENTILADOR)
        )
    ),
    Cuarto(
        nombre = "Baño",
        icono = IconosCuarto.BANO,
        dispositivos = listOf(
            Dispositivo("Luz del espejo", TipoDispositivo.LAMPARA, brillo = 60),
            Dispositivo("Ventilador de baño", TipoDispositivo.VENTILADOR)
        )
    )
)

/** Temperatura con la que arranca la casa, en grados centigrados. */
const val TEMPERATURA_INICIAL = 22

/** Limites del termostato. */
const val TEMPERATURA_MINIMA = 15
const val TEMPERATURA_MAXIMA = 30
