/**
 * Feature: feature/navegacion
 * Sistema de navegacion entre pantallas circulares
 */
package mx.casaconectada.quest.ui.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ColumnScope
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.widthIn
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import mx.casaconectada.quest.ui.theme.EstiloTitulo
import mx.casaconectada.quest.ui.theme.TextoPrincipal

/** Aire de arriba del encabezado: lo baja hasta donde el circulo ya es ancho. */
private val AireEncabezado = 22.dp

/** Alto de la franja donde conviven el boton de regreso y el titulo. */
private val AltoFranjaEncabezado = 48.dp

/** Lo que ocupa el encabezado completo. */
private val AltoEncabezado = AireEncabezado + AltoFranjaEncabezado

/**
 * Andamio comun de las seis pantallas. Encima de [MarcoReloj] agrega lo que se
 * repite en todas: encabezado, boton de regreso y confirmacion.
 *
 * Geometria, que aqui es la mitad del trabajo:
 *
 * - El boton de regreso y el titulo comparten una franja horizontal. No van
 *   literalmente en la esquina superior izquierda porque en un contenedor
 *   redondo esa esquina cae fuera del circulo; la franja se baja 22 dp para que
 *   el boton quede sobre una parte ancha del arco y no encime al contenido.
 * - Con [contenidoDesplazable] en false se reserva abajo el mismo alto que ocupa
 *   el encabezado, para que el bloque de contenido quede centrado en el circulo.
 *   Con true no se reserva nada y la lista aprovecha hasta el borde de abajo.
 */
@Composable
fun PantallaCircular(
    modifier: Modifier = Modifier,
    titulo: String? = null,
    onRegresar: (() -> Unit)? = null,
    mensaje: String? = null,
    onMensajeVisto: () -> Unit = {},
    contenidoDesplazable: Boolean = false,
    contenido: @Composable ColumnScope.() -> Unit
) {
    val hayEncabezado = titulo != null || onRegresar != null

    MarcoReloj(modifier = modifier) {
        Column(
            modifier = Modifier.fillMaxSize(),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            if (hayEncabezado) {
                Spacer(modifier = Modifier.height(AireEncabezado))
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(AltoFranjaEncabezado)
                ) {
                    if (onRegresar != null) {
                        BotonRegreso(
                            onRegresar = onRegresar,
                            modifier = Modifier
                                .align(Alignment.CenterStart)
                                .padding(start = 30.dp)
                        )
                    }
                    if (titulo != null) {
                        Text(
                            text = titulo,
                            style = EstiloTitulo,
                            color = TextoPrincipal,
                            textAlign = TextAlign.Center,
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis,
                            modifier = Modifier
                                .align(Alignment.Center)
                                .widthIn(max = 190.dp)
                        )
                    }
                }
            }

            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .weight(1f),
                verticalArrangement = Arrangement.Center,
                horizontalAlignment = Alignment.CenterHorizontally,
                content = contenido
            )

            if (hayEncabezado && !contenidoDesplazable) {
                Spacer(modifier = Modifier.height(AltoEncabezado))
            }
        }

        Confirmacion(
            mensaje = mensaje,
            onOcultar = onMensajeVisto,
            modifier = Modifier
                .align(Alignment.BottomCenter)
                .offset(y = (-40).dp)
        )
    }
}
