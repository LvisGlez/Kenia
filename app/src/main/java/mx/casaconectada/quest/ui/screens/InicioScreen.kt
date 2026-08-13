/**
 * Feature: feature/inicio
 * Pantalla de inicio con hora temperatura y accesos rapidos
 */
package mx.casaconectada.quest.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.width
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material.icons.filled.Refresh
import androidx.compose.material.icons.filled.Star
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import java.time.LocalTime
import java.time.format.DateTimeFormatter
import kotlinx.coroutines.delay
import mx.casaconectada.quest.data.EstadoCasa
import mx.casaconectada.quest.ui.components.BotonAccion
import mx.casaconectada.quest.ui.components.PantallaCircular
import mx.casaconectada.quest.ui.theme.AcentoPrimario
import mx.casaconectada.quest.ui.theme.AcentoSecundario
import mx.casaconectada.quest.ui.theme.EstiloDato
import mx.casaconectada.quest.ui.theme.EstiloEtiqueta
import mx.casaconectada.quest.ui.theme.EstiloTitulo
import mx.casaconectada.quest.ui.theme.TextoPrincipal
import mx.casaconectada.quest.ui.theme.TextoSecundario

private val AnchoBotonAccion = 80.dp

/**
 * Caratula del reloj: hora arriba, temperatura de la casa al centro y una
 * cuadricula 2x2 de accesos rapidos abajo.
 */
@Composable
fun InicioScreen(
    estado: EstadoCasa,
    onIrACuartos: () -> Unit,
    onIrAEscenas: () -> Unit,
    onIrATermostato: () -> Unit,
    modifier: Modifier = Modifier
) {
    PantallaCircular(
        modifier = modifier,
        mensaje = estado.mensaje,
        onMensajeVisto = estado::ocultarMensaje
    ) {
        Text(
            text = horaActual(),
            style = EstiloTitulo,
            color = TextoSecundario
        )

        Spacer(modifier = Modifier.height(10.dp))

        Text(
            text = "${estado.temperatura}°",
            style = EstiloDato,
            color = TextoPrincipal
        )
        Text(
            text = "Casa",
            style = EstiloEtiqueta,
            color = TextoSecundario
        )

        Spacer(modifier = Modifier.height(18.dp))

        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Row(horizontalArrangement = Arrangement.spacedBy(16.dp)) {
                BotonAccion(
                    icono = Icons.Default.Home,
                    etiqueta = "Cuartos",
                    onClick = onIrACuartos,
                    modifier = Modifier.width(AnchoBotonAccion)
                )
                BotonAccion(
                    icono = Icons.Default.Star,
                    etiqueta = "Escenas",
                    onClick = onIrAEscenas,
                    modifier = Modifier.width(AnchoBotonAccion),
                    colorIcono = AcentoPrimario
                )
            }
            Row(horizontalArrangement = Arrangement.spacedBy(16.dp)) {
                BotonAccion(
                    icono = Icons.Default.Refresh,
                    etiqueta = "Clima",
                    onClick = onIrATermostato,
                    modifier = Modifier.width(AnchoBotonAccion)
                )
                BotonAccion(
                    icono = Icons.Default.PlayArrow,
                    etiqueta = "Cámaras",
                    // No hay pantalla de camaras en esta version: se avisa y ya.
                    onClick = { estado.mostrarMensaje("Sin cámaras vinculadas") },
                    modifier = Modifier.width(AnchoBotonAccion),
                    colorIcono = AcentoSecundario
                )
            }
        }
    }
}

/** Hora del sistema en formato de 24 horas, refrescada cada segundo. */
@Composable
private fun horaActual(): String {
    val formato = remember { DateTimeFormatter.ofPattern("HH:mm") }
    var hora by remember { mutableStateOf(LocalTime.now().format(formato)) }

    LaunchedEffect(Unit) {
        while (true) {
            hora = LocalTime.now().format(formato)
            delay(1_000)
        }
    }
    return hora
}
