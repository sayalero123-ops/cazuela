package es.santacatalina.alejandrosayalero.cazuela.ui.componentes

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.size
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import es.santacatalina.alejandrosayalero.cazuela.ui.theme.CazuelaTheme

@Composable
fun GraficoDificultad(
    dificultad: Int,
    modifier: Modifier = Modifier
) {
    val colorFondo = MaterialTheme.colorScheme.surfaceVariant
    val colorArco = MaterialTheme.colorScheme.tertiary
    val porcentaje = dificultad / 5f

    Canvas(modifier = modifier.size(40.dp)) {
        val grosor = 6.dp.toPx()
        val tamanoArco = Size(size.width - grosor, size.height - grosor)
        val esquina = Offset(grosor / 2, grosor / 2)

        drawArc(
            color = colorFondo,
            startAngle = 0f,
            sweepAngle = 360f,
            useCenter = false,
            topLeft = esquina,
            size = tamanoArco,
            style = Stroke(width = grosor)
        )
        drawArc(
            color = colorArco,
            startAngle = -90f,
            sweepAngle = 360f * porcentaje,
            useCenter = false,
            topLeft = esquina,
            size = tamanoArco,
            style = Stroke(width = grosor, cap = StrokeCap.Round)
        )
    }
}

@Preview(showBackground = true)
@Composable
private fun GraficoDificultadPreview() {
    CazuelaTheme {
        Surface {
            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                GraficoDificultad(dificultad = 1)
                GraficoDificultad(dificultad = 3)
                GraficoDificultad(dificultad = 5)
            }
        }
    }
}