/**
 * Feature: feature/cuartos
 * Listado de cuartos y detalle de dispositivos
 */
package mx.casaconectada.quest.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import mx.casaconectada.quest.data.Cuarto
import mx.casaconectada.quest.ui.components.AnchoLista
import mx.casaconectada.quest.ui.components.PantallaCircular
import mx.casaconectada.quest.ui.components.TarjetaDispositivo

/**
 * Detalle de un cuarto. Recibe el [Cuarto] ya resuelto desde la navegacion.
 *
 * Tocar la tarjeta prende o apaga de verdad el dispositivo; el boton redondo de
 * la derecha, que solo sale en las lamparas, abre el control de luz.
 */
@Composable
fun DetalleCuartoScreen(
    cuarto: Cuarto,
    onAlternarDispositivo: (Int) -> Unit,
    onAbrirControlLuz: (Int) -> Unit,
    onRegresar: () -> Unit,
    modifier: Modifier = Modifier
) {
    PantallaCircular(
        modifier = modifier,
        titulo = cuarto.nombre,
        onRegresar = onRegresar,
        contenidoDesplazable = true
    ) {
        LazyColumn(
            modifier = Modifier
                .width(AnchoLista)
                .fillMaxHeight(),
            verticalArrangement = Arrangement.spacedBy(8.dp),
            contentPadding = PaddingValues(vertical = 8.dp)
        ) {
            itemsIndexed(cuarto.dispositivos) { indice, dispositivo ->
                TarjetaDispositivo(
                    dispositivo = dispositivo,
                    onAlternar = { onAlternarDispositivo(indice) },
                    onAbrirControl = if (dispositivo.tipo.tieneControlDeLuz) {
                        { onAbrirControlLuz(indice) }
                    } else {
                        null
                    }
                )
            }
        }
    }
}
