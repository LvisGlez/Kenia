/**
 * Feature: feature/termostato
 * Dial de termostato con modos frio calor y auto
 */
package mx.casaconectada.quest.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import mx.casaconectada.quest.data.EstadoCasa
import mx.casaconectada.quest.data.ModoClima
import mx.casaconectada.quest.ui.components.ChipModo
import mx.casaconectada.quest.ui.components.PantallaCircular
import mx.casaconectada.quest.ui.components.SuperficieClicable
import mx.casaconectada.quest.ui.components.TamanoMinimoToque
import mx.casaconectada.quest.ui.theme.AcentoSecundario
import mx.casaconectada.quest.ui.theme.EstiloDato
import mx.casaconectada.quest.ui.theme.EstiloEtiqueta
import mx.casaconectada.quest.ui.theme.TextoPrincipal
import mx.casaconectada.quest.ui.theme.TextoSecundario

/**
 * Termostato: grados al centro, un par de botones circulares para ajustarlos y
 * los tres modos de operacion abajo.
 */
@Composable
fun TermostatoScreen(
    estado: EstadoCasa,
    onRegresar: () -> Unit,
    modifier: Modifier = Modifier
) {
    PantallaCircular(
        modifier = modifier,
        titulo = "Clima",
        onRegresar = onRegresar
    ) {
        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            BotonAjuste(simbolo = "−", descripcion = "Bajar", onClick = estado::bajarTemperatura)

            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                Text(
                    text = "${estado.temperatura}°",
                    style = EstiloDato,
                    color = TextoPrincipal
                )
                Text(
                    text = "Objetivo",
                    style = EstiloEtiqueta,
                    color = TextoSecundario
                )
            }

            BotonAjuste(simbolo = "+", descripcion = "Subir", onClick = estado::subirTemperatura)
        }

        Spacer(modifier = Modifier.height(24.dp))

        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            ModoClima.entries.forEach { modo ->
                ChipModo(
                    texto = modo.etiqueta,
                    seleccionado = estado.modo == modo,
                    onClick = { estado.cambiarModo(modo) }
                )
            }
        }
    }
}

/** Boton circular de 64 dp con un simbolo grande. El texto solo no dice mucho a
 *  un lector de pantalla, asi que la descripcion va en la semantica. */
@Composable
private fun BotonAjuste(
    simbolo: String,
    descripcion: String,
    onClick: () -> Unit
) {
    SuperficieClicable(
        onClick = onClick,
        modifier = Modifier
            .size(TamanoMinimoToque)
            .semantics { contentDescription = descripcion },
        forma = CircleShape
    ) {
        Text(
            text = simbolo,
            style = EstiloDato.copy(fontSize = 30.sp),
            color = AcentoSecundario
        )
    }
}
