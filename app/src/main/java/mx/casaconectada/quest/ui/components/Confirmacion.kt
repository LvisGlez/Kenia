/**
 * Feature: feature/escenas
 * Escenas rapidas con confirmacion visual
 */
package mx.casaconectada.quest.ui.components

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import kotlinx.coroutines.delay
import mx.casaconectada.quest.ui.theme.AcentoPrimario
import mx.casaconectada.quest.ui.theme.EstiloTarjeta
import mx.casaconectada.quest.ui.theme.FondoReloj

private const val DURACION_VISIBLE_MS = 1800L

private val FormaAviso = RoundedCornerShape(18.dp)

/**
 * Avisito ambar que aparece abajo del reloj y se va solo.
 *
 * Recuerda el ultimo texto para que no se vacie a medio fundido de salida.
 */
@Composable
fun Confirmacion(
    mensaje: String?,
    onOcultar: () -> Unit,
    modifier: Modifier = Modifier
) {
    var ultimo by remember { mutableStateOf("") }

    LaunchedEffect(mensaje) {
        if (mensaje != null) {
            ultimo = mensaje
            delay(DURACION_VISIBLE_MS)
            onOcultar()
        }
    }

    AnimatedVisibility(
        visible = mensaje != null,
        enter = fadeIn(animationSpec = tween(durationMillis = 200)),
        exit = fadeOut(animationSpec = tween(durationMillis = 300)),
        modifier = modifier
    ) {
        Box(
            modifier = Modifier
                .widthIn(max = 210.dp)
                // La sombra importa: el aviso flota sobre una lista, y sin ella
                // se confunde con un elemento mas en lugar de leerse como capa.
                .shadow(12.dp, FormaAviso, spotColor = Color.Black)
                .clip(FormaAviso)
                .background(AcentoPrimario)
                .padding(horizontal = 16.dp, vertical = 8.dp)
        ) {
            Text(
                text = ultimo,
                style = EstiloTarjeta,
                color = FondoReloj,
                textAlign = TextAlign.Center,
                maxLines = 2
            )
        }
    }
}
