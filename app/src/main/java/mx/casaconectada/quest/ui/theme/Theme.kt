/**
 * Feature: feature/setup-proyecto
 * Configuracion inicial del proyecto y tema Wear OS
 */
package mx.casaconectada.quest.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.runtime.Composable

/**
 * Esquema unico y oscuro. No se usa color dinamico ni modo claro: la app siempre
 * debe verse como un reloj negro, sin importar el tema del sistema del visor.
 */
private val EsquemaReloj = darkColorScheme(
    primary = AcentoPrimario,
    onPrimary = FondoReloj,
    secondary = AcentoSecundario,
    onSecondary = FondoReloj,
    background = FondoReloj,
    onBackground = TextoPrincipal,
    surface = SuperficieTarjeta,
    onSurface = TextoPrincipal,
    surfaceVariant = EstadoApagado,
    onSurfaceVariant = TextoSecundario,
    outline = MetalClaro
)

@Composable
fun CasaConectadaTheme(content: @Composable () -> Unit) {
    MaterialTheme(
        colorScheme = EsquemaReloj,
        typography = Typography,
        content = content
    )
}
