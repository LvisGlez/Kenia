/**
 * Feature: feature/navegacion
 * Sistema de navegacion entre pantallas circulares
 */
package mx.casaconectada.quest

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import mx.casaconectada.quest.navigation.NavegacionCasa
import mx.casaconectada.quest.ui.theme.CasaConectadaTheme

/**
 * Unica Activity de la app. No hay Scaffold ni barras del sistema: el reloj se
 * dibuja sobre la pantalla completa, que en el Quest es un panel 2D flotante.
 */
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            CasaConectadaTheme {
                NavegacionCasa()
            }
        }
    }
}
