/**
 * Feature: feature/control-luz
 * Control de brillo y tono de la luz
 */
package mx.casaconectada.quest.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.width
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import kotlin.math.roundToInt
import mx.casaconectada.quest.data.ColoresDeLuz
import mx.casaconectada.quest.data.Dispositivo
import mx.casaconectada.quest.ui.components.BotonEncendido
import mx.casaconectada.quest.ui.components.PantallaCircular
import mx.casaconectada.quest.ui.components.PuntoColor
import mx.casaconectada.quest.ui.components.SliderVertical
import mx.casaconectada.quest.ui.theme.EstiloTitulo
import mx.casaconectada.quest.ui.theme.TextoPrincipal
import mx.casaconectada.quest.ui.theme.TextoSecundario

/**
 * Control fino de una lampara: brillo con slider vertical, color entre cuatro
 * opciones y un boton grande de encendido.
 */
@Composable
fun ControlLuzScreen(
    dispositivo: Dispositivo,
    onCambiarBrillo: (Int) -> Unit,
    onCambiarColor: (Int) -> Unit,
    onAlternar: () -> Unit,
    onRegresar: () -> Unit,
    modifier: Modifier = Modifier
) {
    val colorActual = ColoresDeLuz.getOrElse(dispositivo.colorIndice) { ColoresDeLuz.first() }

    PantallaCircular(
        modifier = modifier,
        titulo = dispositivo.nombre,
        onRegresar = onRegresar
    ) {
        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(20.dp)
        ) {
            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                Text(
                    text = "${dispositivo.brillo}%",
                    style = EstiloTitulo,
                    color = if (dispositivo.encendido) TextoPrincipal else TextoSecundario
                )
                Spacer(modifier = Modifier.height(6.dp))
                SliderVertical(
                    valor = dispositivo.brillo.toFloat(),
                    onValorChange = { onCambiarBrillo(it.roundToInt()) },
                    modifier = Modifier
                        .width(64.dp)
                        .height(110.dp),
                    colorActivo = colorActual
                )
            }

            BotonEncendido(
                encendido = dispositivo.encendido,
                onClick = onAlternar
            )
        }

        Spacer(modifier = Modifier.height(12.dp))

        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            ColoresDeLuz.forEachIndexed { indice, color ->
                PuntoColor(
                    color = color,
                    seleccionado = indice == dispositivo.colorIndice,
                    onClick = { onCambiarColor(indice) }
                )
            }
        }
    }
}
