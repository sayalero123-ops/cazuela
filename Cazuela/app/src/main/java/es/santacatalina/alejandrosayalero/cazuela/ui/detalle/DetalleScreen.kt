package es.santacatalina.alejandrosayalero.cazuela.ui.detalle

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.setValue
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.PreviewLightDark
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import es.santacatalina.alejandrosayalero.cazuela.R
import es.santacatalina.alejandrosayalero.cazuela.data.Receta
import es.santacatalina.alejandrosayalero.cazuela.data.RecetasEjemplo
import es.santacatalina.alejandrosayalero.cazuela.ui.RecetasViewModel
import es.santacatalina.alejandrosayalero.cazuela.ui.componentes.GraficoDificultad
import es.santacatalina.alejandrosayalero.cazuela.ui.theme.CazuelaTheme

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DetalleScreen(
    id: Int,
    onVolver: () -> Unit,
    onEditar: () -> Unit,
    onBorrar: () -> Unit,
    modifier: Modifier = Modifier,
    viewModel: RecetasViewModel = viewModel()
) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()
    val receta = uiState.recetas.find { it.id == id }
    var recetaABorrar by remember { mutableStateOf<Receta?>(null) }

    Scaffold(
        modifier = modifier,
        topBar = {
            TopAppBar(
                title = {
                    Text(
                        text = receta?.titulo ?: "",
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis
                    )
                },
                navigationIcon = {
                    IconButton(onClick = onVolver) {
                        Icon(
                            painter = painterResource(R.drawable.ic_arrow_back),
                            contentDescription = stringResource(R.string.volver)
                        )
                    }
                },
                actions = {
                    if (receta != null) {
                        IconButton(onClick = { viewModel.alternarFavorita(id) }) {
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
                        IconButton(onClick = onEditar) {
                            Icon(
                                painter = painterResource(R.drawable.ic_edit),
                                contentDescription = stringResource(R.string.editar)
                            )
                        }
                        IconButton(onClick = { recetaABorrar = receta }) {
                            Icon(
                                painter = painterResource(R.drawable.ic_delete),
                                contentDescription = stringResource(R.string.borrar)
                            )
                        }
                    }
                }
            )
        }
    ) { innerPadding ->
        if (receta == null) {
            Text(
                text = stringResource(R.string.receta_no_existe),
                modifier = Modifier.padding(innerPadding).padding(16.dp)
            )
        } else {
            DetalleContenido(receta = receta, modifier = Modifier.padding(innerPadding))
        }
    }

    recetaABorrar?.let { r ->
        AlertDialog(
            onDismissRequest = { recetaABorrar = null },
            title = { Text(stringResource(R.string.dialogo_borrar_titulo)) },
            text = { Text(stringResource(R.string.dialogo_borrar_texto, r.titulo)) },
            confirmButton = {
                TextButton(onClick = {
                    recetaABorrar = null
                    onBorrar()
                }) { Text(stringResource(R.string.borrar)) }
            },
            dismissButton = {
                TextButton(onClick = { recetaABorrar = null }) {
                    Text(stringResource(R.string.cancelar))
                }
            }
        )
    }
}
@Composable
fun DetalleContenido(
    receta: Receta,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
    ) {
        Image(
            painterResource(receta.imagen),
            contentDescription = null,
            contentScale = ContentScale.Crop,
            modifier = Modifier
                .fillMaxWidth()
                .height(240.dp)
        )

        Column(modifier = Modifier.padding(16.dp)) {
            Text(
                text = receta.titulo,
                style = MaterialTheme.typography.headlineMedium
            )
            Row(
            ) {
                Text(
                    text = stringResource(receta.tipo.nombre),
                    style = MaterialTheme.typography.bodyLarge,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )

                Spacer(Modifier.width(16.dp))

                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(
                        painter = painterResource(R.drawable.ic_reloj),
                        contentDescription = null,
                        tint = MaterialTheme.colorScheme.onSurfaceVariant,
                        modifier = Modifier.size(18.dp)
                    )
                    Spacer(Modifier.width(4.dp))
                    Text(
                        text = stringResource(R.string.tiempo_minutos, receta.tiempoMin),
                        style = MaterialTheme.typography.bodyLarge,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }

            Row(
                verticalAlignment = Alignment.CenterVertically,
                modifier = Modifier.padding(top = 8.dp)
            ) {
                GraficoDificultad(dificultad = receta.dificultad)
                Spacer(Modifier.width(12.dp))
                Text(
                    text = stringResource(R.string.dificultad, receta.dificultad),
                    style = MaterialTheme.typography.bodyLarge,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
            Spacer(Modifier.height(24.dp))

            Text(
                text = stringResource(R.string.ingredientes),
                style = MaterialTheme.typography.titleMedium
            )
            receta.ingredientes.forEach { ingrediente -> Text("• $ingrediente") }

            Spacer(Modifier.height(24.dp))

            Text(
                text = stringResource(R.string.preparacion),
                style = MaterialTheme.typography.titleMedium
            )
            receta.preparacion.forEachIndexed { indice, paso -> Text("${indice + 1}. $paso", style = MaterialTheme.typography.bodyLarge) }
        }
    }
}

@PreviewLightDark
@Composable
private fun DetalleContenidoPreview(){
    CazuelaTheme{
        Surface{
            DetalleContenido(receta = RecetasEjemplo.recetas[2])
        }
    }
}