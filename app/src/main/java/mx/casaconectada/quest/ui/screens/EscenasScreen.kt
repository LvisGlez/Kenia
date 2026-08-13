/**
 * Feature: feature/escenas
 * Escenas rapidas con confirmacion visual
 */
package mx.casaconectada.quest.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import mx.casaconectada.quest.data.Escena
import mx.casaconectada.quest.data.EstadoCasa
import mx.casaconectada.quest.ui.components.AnchoLista
import mx.casaconectada.quest.ui.components.ChipEscena
import mx.casaconectada.quest.ui.components.PantallaCircular

/**
 * Escenas: cuatro chips apilados. Activar uno mueve varios dispositivos de
 * golpe (y de paso la temperatura) y deja un mensaje breve de confirmacion.
 */
@Composable
fun EscenasScreen(
    estado: EstadoCasa,
    onRegresar: () -> Unit,
    modifier: Modifier = Modifier
) {
    PantallaCircular(
        modifier = modifier,
        titulo = "Escenas",
        onRegresar = onRegresar,
        mensaje = estado.mensaje,
        onMensajeVisto = estado::ocultarMensaje,
        contenidoDesplazable = true
    ) {
        LazyColumn(
            modifier = Modifier
                .width(AnchoLista)
                .fillMaxHeight(),
            verticalArrangement = Arrangement.spacedBy(8.dp),
            contentPadding = PaddingValues(vertical = 8.dp)
        ) {
            items(Escena.entries) { escena ->
                ChipEscena(
                    texto = escena.etiqueta,
                    onClick = { estado.aplicarEscena(escena) }
                )
            }
        }
    }
}
