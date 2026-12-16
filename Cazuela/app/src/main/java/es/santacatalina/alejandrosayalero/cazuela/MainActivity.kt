package es.santacatalina.alejandrosayalero.cazuela

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import es.santacatalina.alejandrosayalero.cazuela.navegacion.CazuelaNav
import es.santacatalina.alejandrosayalero.cazuela.ui.theme.CazuelaTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            CazuelaTheme {
                CazuelaNav()
            }
        }
    }
}