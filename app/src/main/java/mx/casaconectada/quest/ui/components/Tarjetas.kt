/**
 * Feature: feature/cuartos
 * Listado de cuartos y detalle de dispositivos
 */
package mx.casaconectada.quest.ui.components

import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.tween
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.KeyboardArrowRight
import androidx.compose.material.icons.filled.Star
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import mx.casaconectada.quest.data.Cuarto
import mx.casaconectada.quest.data.Dispositivo
import mx.casaconectada.quest.ui.theme.AcentoPrimario
import mx.casaconectada.quest.ui.theme.EstadoApagado
import mx.casaconectada.quest.ui.theme.EstiloEtiqueta
import mx.casaconectada.quest.ui.theme.EstiloTarjeta
import mx.casaconectada.quest.ui.theme.FondoReloj
import mx.casaconectada.quest.ui.theme.SuperficieTarjeta
import mx.casaconectada.quest.ui.theme.TextoPrincipal
import mx.casaconectada.quest.ui.theme.TextoSecundario

/**
 * Ancho de las listas. Es angosto a proposito: dentro del circulo util (362 dp)
 * este es mas o menos el ancho maximo que no se recorta por la curva en los
 * extremos superior e inferior del area de contenido.
 */
val AnchoLista = 248.dp

/**
 * Fila de la lista de cuartos: icono, nombre y cuantos dispositivos estan
 * encendidos ahora mismo.
 */
@Composable
fun FilaCuarto(
    cuarto: Cuarto,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    val hayEncendidos = cuarto.encendidos > 0
    SuperficieClicable(
        onClick = onClick,
        modifier = modifier
            .fillMaxWidth()
            .height(64.dp),
        alineacion = Alignment.CenterStart
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 14.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Icon(
                imageVector = cuarto.icono,
                contentDescription = null,
                tint = if (hayEncendidos) AcentoPrimario else TextoSecundario,
                modifier = Modifier.size(24.dp)
            )
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = cuarto.nombre,
                    style = EstiloTarjeta,
                    color = TextoPrincipal,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
                Text(
                    text = cuarto.resumen,
                    style = EstiloEtiqueta,
                    color = if (hayEncendidos) AcentoPrimario else TextoSecundario,
                    maxLines = 1
                )
            }
            Icon(
                imageVector = Icons.AutoMirrored.Filled.KeyboardArrowRight,
                contentDescription = null,
                tint = TextoSecundario,
                modifier = Modifier.size(20.dp)
            )
        }
    }
}

/**
 * Tarjeta de un dispositivo. Tocarla enciende o apaga de verdad.
 *
 * Encendida se pinta ambar con texto negro, apagada gris oscuro con texto gris.
 * Si se pasa [onAbrirControl] (solo las lamparas) aparece a la derecha un boton
 * de 64 dp que lleva a la pantalla de control de luz.
 */
@Composable
fun TarjetaDispositivo(
    dispositivo: Dispositivo,
    onAlternar: () -> Unit,
    modifier: Modifier = Modifier,
    onAbrirControl: (() -> Unit)? = null
) {
    val encendido = dispositivo.encendido
    val fondo by animateColorAsState(
        targetValue = if (encendido) AcentoPrimario else EstadoApagado,
        animationSpec = tween(durationMillis = 200),
        label = "fondoTarjeta"
    )
    val colorTexto = if (encendido) FondoReloj else TextoSecundario

    Row(
        modifier = modifier.fillMaxWidth(),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        SuperficieClicable(
            onClick = onAlternar,
            modifier = Modifier
                .weight(1f)
                .height(72.dp),
            forma = RoundedCornerShape(20.dp),
            colorFondo = fondo,
            alineacion = Alignment.CenterStart
        ) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 14.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                Icon(
                    imageVector = dispositivo.tipo.icono,
                    contentDescription = null,
                    tint = colorTexto,
                    modifier = Modifier.size(22.dp)
                )
                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        text = dispositivo.nombre,
                        style = EstiloTarjeta,
                        color = colorTexto,
                        maxLines = 2,
                        overflow = TextOverflow.Ellipsis
                    )
                    Text(
                        text = textoEstado(dispositivo),
                        style = EstiloEtiqueta,
                        color = colorTexto.copy(alpha = 0.75f),
                        maxLines = 1
                    )
                }
            }
        }

        if (onAbrirControl != null) {
            SuperficieClicable(
                onClick = onAbrirControl,
                modifier = Modifier.size(64.dp),
                forma = CircleShape,
                colorFondo = SuperficieTarjeta
            ) {
                Icon(
                    imageVector = Icons.AutoMirrored.Filled.KeyboardArrowRight,
                    contentDescription = "Ajustar ${dispositivo.nombre}",
                    tint = TextoPrincipal,
                    modifier = Modifier.size(24.dp)
                )
            }
        } else {
            // Hueco del mismo ancho, para que todas las tarjetas de la lista
            // terminen alineadas aunque el dispositivo no tenga control de luz.
            Spacer(modifier = Modifier.width(64.dp))
        }
    }
}

private fun textoEstado(dispositivo: Dispositivo): String {
    val base = dispositivo.tipo.estado(dispositivo.encendido)
    return if (dispositivo.encendido && dispositivo.tipo.tieneControlDeLuz) {
        "$base · ${dispositivo.brillo}%"
    } else {
        base
    }
}

/** Chip grande y apilado de la pantalla de escenas. */
@Composable
fun ChipEscena(
    texto: String,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    colorIcono: Color = AcentoPrimario
) {
    SuperficieClicable(
        onClick = onClick,
        modifier = modifier
            .fillMaxWidth()
            .height(64.dp),
        forma = RoundedCornerShape(20.dp),
        alineacion = Alignment.CenterStart
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Icon(
                imageVector = Icons.Default.Star,
                contentDescription = null,
                tint = colorIcono,
                modifier = Modifier.size(22.dp)
            )
            Text(
                text = texto,
                style = EstiloTarjeta,
                color = TextoPrincipal,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis
            )
        }
    }
}
