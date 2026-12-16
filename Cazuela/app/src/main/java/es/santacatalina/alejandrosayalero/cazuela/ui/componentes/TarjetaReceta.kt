package es.santacatalina.alejandrosayalero.cazuela.ui.componentes

import androidx.compose.foundation.Image
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.material3.Card
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.PreviewLightDark
import androidx.compose.ui.unit.dp
import es.santacatalina.alejandrosayalero.cazuela.R
import es.santacatalina.alejandrosayalero.cazuela.data.Receta
import es.santacatalina.alejandrosayalero.cazuela.data.RecetasEjemplo
import es.santacatalina.alejandrosayalero.cazuela.ui.theme.CazuelaTheme

@Composable
fun TarjetaReceta(
    receta: Receta,
    onClick: () -> Unit,
    onFavoritaClick:() -> Unit,
    modifier: Modifier = Modifier
) {
    val etiquetaClick = stringResource(R.string.ver_receta)
    Card(modifier = modifier.fillMaxWidth().clickable(onClickLabel = etiquetaClick, onClick = onClick)) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            Image(
                painter = painterResource(id = receta.imagen),
                contentDescription = null,
                contentScale = ContentScale.Crop,
                modifier = Modifier.size(96.dp)
            )
            Column(modifier = Modifier.weight(1f).padding(16.dp)) {
                Text(
                    text = receta.titulo,
                    style = MaterialTheme.typography.titleMedium
                )
                Text(
                    text = stringResource(receta.tipo.nombre),
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(
                        painter = painterResource(R.drawable.ic_reloj),
                        contentDescription = null,
                        tint = MaterialTheme.colorScheme.onSurfaceVariant,
                        modifier = Modifier.size(16.dp)
                    )
                    Spacer(Modifier.width(4.dp))
                    Text(
                        text = stringResource(R.string.tiempo_minutos, receta.tiempoMin),
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }
            IconButton(onClick = onFavoritaClick) {
                Icon(
                    painter = painterResource(
                        if (receta.favorita) R.drawable.ic_favorito else R.drawable.ic_no_favorito
                    ),
                    contentDescription = stringResource(
                        if (receta.favorita) R.string.quitar_favorita else R.string.marcar_favorita
                    ),
                    tint = MaterialTheme.colorScheme.tertiary
                )
            }
        }
    }
}

@PreviewLightDark
@Composable
private fun TarjetaRecetaPreview() {
    CazuelaTheme {
        TarjetaReceta(
            receta = RecetasEjemplo.recetas[0],
            onFavoritaClick = {},
            onClick = {}
        )
    }
}