/**
 * Feature: feature/inicio
 * Pantalla de inicio con hora temperatura y accesos rapidos
 */
package mx.casaconectada.quest.ui.components

import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.tween
import androidx.compose.foundation.LocalIndication
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.interaction.collectIsHoveredAsState
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxScope
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.defaultMinSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import mx.casaconectada.quest.ui.theme.AcentoPrimario
import mx.casaconectada.quest.ui.theme.AcentoSecundario
import mx.casaconectada.quest.ui.theme.EstadoApagado
import mx.casaconectada.quest.ui.theme.EstiloEtiqueta
import mx.casaconectada.quest.ui.theme.EstiloTitulo
import mx.casaconectada.quest.ui.theme.FondoReloj
import mx.casaconectada.quest.ui.theme.Hover
import mx.casaconectada.quest.ui.theme.SuperficieTarjeta
import mx.casaconectada.quest.ui.theme.TextoPrincipal
import mx.casaconectada.quest.ui.theme.TextoSecundario

/**
 * Tamano minimo de cualquier cosa clicable. Apuntar con el control del Quest es
 * bastante menos preciso que tocar con el dedo, asi que nada baja de aqui.
 */
val TamanoMinimoToque = 64.dp

/**
 * Base de todos los elementos clicables de la app.
 *
 * Comparte su [MutableInteractionSource] entre `clickable` y
 * `collectIsHoveredAsState`, que es lo que permite pintar el resaltado cuando el
 * rayo del control se posa encima, sin necesidad de hacer clic.
 */
@Composable
fun SuperficieClicable(
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    forma: Shape = RoundedCornerShape(20.dp),
    colorFondo: Color = SuperficieTarjeta,
    alineacion: Alignment = Alignment.Center,
    habilitado: Boolean = true,
    contenido: @Composable BoxScope.() -> Unit
) {
    val fuenteInteraccion = remember { MutableInteractionSource() }
    val hover by fuenteInteraccion.collectIsHoveredAsState()
    val velo by animateColorAsState(
        targetValue = if (hover && habilitado) Hover else Color.Transparent,
        animationSpec = tween(durationMillis = 150),
        label = "veloHover"
    )

    Box(
        modifier = modifier
            .defaultMinSize(minWidth = TamanoMinimoToque, minHeight = TamanoMinimoToque)
            .clip(forma)
            .background(colorFondo)
            .background(velo)
            .clickable(
                interactionSource = fuenteInteraccion,
                indication = LocalIndication.current,
                enabled = habilitado,
                onClick = onClick
            ),
        contentAlignment = alineacion,
        content = contenido
    )
}

/**
 * Boton de regreso circular de 40 dp. Va en todas las pantallas que no son
 * Inicio, porque el gesto de deslizar para regresar no funciona bien con el
 * control del Quest.
 */
@Composable
fun BotonRegreso(onRegresar: () -> Unit, modifier: Modifier = Modifier) {
    SuperficieClicable(
        onClick = onRegresar,
        modifier = modifier.size(40.dp),
        forma = CircleShape
    ) {
        Icon(
            imageVector = Icons.AutoMirrored.Filled.ArrowBack,
            contentDescription = "Regresar",
            tint = TextoPrincipal,
            modifier = Modifier.size(20.dp)
        )
    }
}

/**
 * Boton circular de 64 dp con icono y etiqueta debajo. Es el ladrillo de la
 * cuadricula de accesos rapidos del Inicio.
 */
@Composable
fun BotonAccion(
    icono: ImageVector,
    etiqueta: String,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    colorIcono: Color = AcentoSecundario
) {
    Column(
        modifier = modifier,
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(4.dp)
    ) {
        SuperficieClicable(
            onClick = onClick,
            modifier = Modifier.size(TamanoMinimoToque),
            forma = CircleShape
        ) {
            Icon(
                imageVector = icono,
                contentDescription = etiqueta,
                tint = colorIcono,
                modifier = Modifier.size(26.dp)
            )
        }
        Text(
            text = etiqueta,
            style = EstiloEtiqueta,
            color = TextoSecundario,
            textAlign = TextAlign.Center
        )
    }
}

/**
 * Chip seleccionable de 64 dp de alto, para los modos del termostato.
 * Activo se pinta en ambar con texto negro.
 */
@Composable
fun ChipModo(
    texto: String,
    seleccionado: Boolean,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    SuperficieClicable(
        onClick = onClick,
        modifier = modifier.height(TamanoMinimoToque),
        forma = RoundedCornerShape(20.dp),
        colorFondo = if (seleccionado) AcentoPrimario else SuperficieTarjeta
    ) {
        Text(
            text = texto,
            style = EstiloTitulo,
            color = if (seleccionado) FondoReloj else TextoPrincipal,
            modifier = Modifier.padding(horizontal = 10.dp)
        )
    }
}

/**
 * Muestra de color para la pantalla de control de luz. El area clicable mide los
 * 64 dp completos aunque el circulo de color se dibuje mas chico; la
 * seleccionada lleva un anillo ambar.
 */
@Composable
fun PuntoColor(
    color: Color,
    seleccionado: Boolean,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    SuperficieClicable(
        onClick = onClick,
        modifier = modifier.size(TamanoMinimoToque),
        forma = CircleShape,
        colorFondo = Color.Transparent
    ) {
        Box(
            modifier = Modifier
                .size(60.dp)
                .border(
                    width = if (seleccionado) 3.dp else 0.dp,
                    color = if (seleccionado) AcentoPrimario else Color.Transparent,
                    shape = CircleShape
                ),
            contentAlignment = Alignment.Center
        ) {
            Box(
                modifier = Modifier
                    .size(42.dp)
                    .clip(CircleShape)
                    .background(color)
            )
        }
    }
}

/**
 * Boton grande de encendido y apagado. Ambar solido cuando esta prendido,
 * gris oscuro cuando no.
 */
@Composable
fun BotonEncendido(
    encendido: Boolean,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    diametro: Dp = 96.dp
) {
    SuperficieClicable(
        onClick = onClick,
        modifier = modifier.size(diametro),
        forma = CircleShape,
        colorFondo = if (encendido) AcentoPrimario else EstadoApagado
    ) {
        Text(
            text = if (encendido) "ON" else "OFF",
            style = EstiloTitulo,
            color = if (encendido) FondoReloj else TextoSecundario
        )
    }
}
