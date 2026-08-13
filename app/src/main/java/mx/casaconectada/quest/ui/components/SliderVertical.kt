/**
 * Feature: feature/control-luz
 * Control de brillo y tono de la luz
 */
package mx.casaconectada.quest.ui.components

import androidx.compose.material3.Slider
import androidx.compose.material3.SliderDefaults
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.TransformOrigin
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.layout.layout
import androidx.compose.ui.unit.Constraints
import mx.casaconectada.quest.ui.theme.AcentoPrimario
import mx.casaconectada.quest.ui.theme.EstadoApagado

/**
 * Slider vertical. Compose solo trae el Slider horizontal, asi que se gira 90
 * grados con `graphicsLayer` y se intercambian ancho y alto en un `layout`
 * propio. El giro tambien aplica a los eventos de puntero, asi que arrastrar
 * hacia arriba sube el valor.
 *
 * Quien lo use debe darle un tamano fijo, por ejemplo
 * `Modifier.width(64.dp).height(150.dp)`.
 */
@Composable
fun SliderVertical(
    valor: Float,
    onValorChange: (Float) -> Unit,
    modifier: Modifier = Modifier,
    rango: ClosedFloatingPointRange<Float> = 0f..100f,
    colorActivo: Color = AcentoPrimario
) {
    Slider(
        value = valor,
        onValueChange = onValorChange,
        valueRange = rango,
        colors = SliderDefaults.colors(
            thumbColor = colorActivo,
            activeTrackColor = colorActivo,
            inactiveTrackColor = EstadoApagado
        ),
        modifier = modifier
            .graphicsLayer {
                rotationZ = 270f
                transformOrigin = TransformOrigin(0f, 0f)
            }
            .layout { measurable, constraints ->
                val medido = measurable.measure(
                    Constraints(
                        minWidth = constraints.minHeight,
                        maxWidth = constraints.maxHeight,
                        minHeight = constraints.minWidth,
                        maxHeight = constraints.maxWidth
                    )
                )
                layout(medido.height, medido.width) {
                    medido.place(-medido.width, 0)
                }
            }
    )
}
