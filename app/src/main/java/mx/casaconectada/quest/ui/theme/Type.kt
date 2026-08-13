/**
 * Feature: feature/setup-proyecto
 * Configuracion inicial del proyecto y tema Wear OS
 */
package mx.casaconectada.quest.ui.theme

import androidx.compose.material3.Typography
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp

/** "sans-serif" del sistema, que en Android y Horizon OS es Roboto. */
val Roboto = FontFamily.SansSerif

/** Titulo de pantalla: 20sp Medium. */
val EstiloTitulo = TextStyle(
    fontFamily = Roboto,
    fontWeight = FontWeight.Medium,
    fontSize = 20.sp,
    lineHeight = 24.sp
)

/** Dato principal (hora, temperatura, grados): 34sp Bold. */
val EstiloDato = TextStyle(
    fontFamily = Roboto,
    fontWeight = FontWeight.Bold,
    fontSize = 34.sp,
    lineHeight = 40.sp
)

/** Texto dentro de tarjetas: 16sp Regular. */
val EstiloTarjeta = TextStyle(
    fontFamily = Roboto,
    fontWeight = FontWeight.Normal,
    fontSize = 16.sp,
    lineHeight = 20.sp
)

/** Etiquetas y subtitulos: 13sp Regular. */
val EstiloEtiqueta = TextStyle(
    fontFamily = Roboto,
    fontWeight = FontWeight.Normal,
    fontSize = 13.sp,
    lineHeight = 16.sp
)

/**
 * Los cuatro estilos anteriores mapeados a los slots de Material 3, para que
 * los componentes de la libreria (Text, Slider, etc.) hereden la tipografia.
 */
val Typography = Typography(
    titleLarge = EstiloTitulo,
    headlineLarge = EstiloDato,
    bodyLarge = EstiloTarjeta,
    labelMedium = EstiloEtiqueta
)
