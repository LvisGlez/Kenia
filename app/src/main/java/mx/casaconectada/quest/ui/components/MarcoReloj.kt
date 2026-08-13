/**
 * Feature: feature/navegacion
 * Sistema de navegacion entre pantallas circulares
 */
package mx.casaconectada.quest.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxScope
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.unit.Density
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.min
import mx.casaconectada.quest.ui.theme.FondoPantalla
import mx.casaconectada.quest.ui.theme.FondoReloj
import mx.casaconectada.quest.ui.theme.MetalClaro
import mx.casaconectada.quest.ui.theme.MetalOscuro

/** Diametro exterior de la caja del reloj. */
val DiametroReloj = 450.dp

/** Grosor del marco metalico. */
val GrosorMarco = 12.dp

/** Margen que se respeta desde el borde interior del marco. */
val MargenInterior = 32.dp

/** Diametro util para el contenido, ya descontando marco y margen. */
val DiametroContenido = DiametroReloj - (GrosorMarco + MargenInterior) * 2

/** Gradiente que simula acero cepillado: oscuro, claro, oscuro. */
val GradienteMetal = Brush.linearGradient(listOf(MetalOscuro, MetalClaro, MetalOscuro))

private val FormaCorona = RoundedCornerShape(4.dp)

/**
 * Contenedor reutilizable que dibuja el reloj completo: fondo de pantalla,
 * caja circular con marco metalico, corona lateral y sombra externa.
 *
 * El [contenido] se coloca dentro del circulo, recortado por el, y con
 * [MargenInterior] de aire desde el borde interior del marco.
 *
 * Toda la interfaz esta dibujada contra un lienzo fijo de [DiametroReloj]. En
 * pantallas mas chicas que eso (por ejemplo un emulador Wear de 240 dp) el
 * reloj no cabria y las medidas absolutas de las pantallas se recortarian, asi
 * que en lugar de encoger cada pieza se baja la densidad del subarbol: un dp
 * pasa a valer menos pixeles y el diseno entero se reduce parejo, texto
 * incluido. Al no haber transformaciones de por medio, el area tactil de cada
 * control sigue coincidiendo con lo que se ve.
 */
@Composable
fun MarcoReloj(
    modifier: Modifier = Modifier,
    contenido: @Composable BoxScope.() -> Unit
) {
    BoxWithConstraints(
        modifier = modifier
            .fillMaxSize()
            .background(FondoPantalla),
        contentAlignment = Alignment.Center
    ) {
        val densidad = LocalDensity.current
        // Solo se encoge: en pantallas grandes el reloj se queda en su tamano.
        val escala = (min(maxWidth, maxHeight) / DiametroReloj).coerceAtMost(1f)

        CompositionLocalProvider(
            LocalDensity provides Density(densidad.density * escala, densidad.fontScale)
        ) {
            // Caja auxiliar: mide lo mismo que el circulo, y deja que la corona
            // sobresalga por la derecha sin recortarse.
            Box(contentAlignment = Alignment.Center) {

                // La corona va primero para que el circulo la tape en la union.
                Box(
                    modifier = Modifier
                        .align(Alignment.CenterEnd)
                        .offset(x = 12.dp)
                        .size(width = 16.dp, height = 48.dp)
                        .shadow(8.dp, FormaCorona, spotColor = Color(0xFF3A3A3A))
                        .background(GradienteMetal, FormaCorona)
                )

                Box(
                    modifier = Modifier
                        .size(DiametroReloj)
                        // El fondo de pantalla ya es casi negro, asi que una
                        // sombra negra seria invisible: se tinta en gris para
                        // que flote.
                        .shadow(
                            elevation = 24.dp,
                            shape = CircleShape,
                            ambientColor = Color(0xFF2A2A2A),
                            spotColor = Color(0xFF3A3A3A)
                        )
                        .clip(CircleShape)
                        .background(FondoReloj)
                        .border(GrosorMarco, GradienteMetal, CircleShape)
                        .padding(GrosorMarco + MargenInterior),
                    contentAlignment = Alignment.Center,
                    content = contenido
                )
            }
        }
    }
}
