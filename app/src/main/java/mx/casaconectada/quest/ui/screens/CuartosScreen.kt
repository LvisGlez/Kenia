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
import mx.casaconectada.quest.data.EstadoCasa
import mx.casaconectada.quest.ui.components.AnchoLista
import mx.casaconectada.quest.ui.components.FilaCuarto
import mx.casaconectada.quest.ui.components.PantallaCircular

/**
 * Lista de los cuartos de la casa. Cada fila muestra cuantos dispositivos tiene
 * encendidos en este momento y lleva al detalle del cuarto.
 */
@Composable
fun CuartosScreen(
    estado: EstadoCasa,
    onAbrirCuarto: (Int) -> Unit,
    onRegresar: () -> Unit,
    modifier: Modifier = Modifier
) {
    PantallaCircular(
        modifier = modifier,
        titulo = "Cuartos",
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
            itemsIndexed(estado.cuartos) { indice, cuarto ->
                FilaCuarto(
                    cuarto = cuarto,
                    onClick = { onAbrirCuarto(indice) }
                )
            }
        }
    }
}
