package es.santacatalina.alejandrosayalero.cazuela.ui.lista

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.PreviewLightDark
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import es.santacatalina.alejandrosayalero.cazuela.R
import es.santacatalina.alejandrosayalero.cazuela.data.TipoPlato
import es.santacatalina.alejandrosayalero.cazuela.ui.RecetasUiState
import es.santacatalina.alejandrosayalero.cazuela.ui.RecetasViewModel
import es.santacatalina.alejandrosayalero.cazuela.ui.componentes.TarjetaReceta
import es.santacatalina.alejandrosayalero.cazuela.ui.theme.CazuelaTheme
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ListaScreen(
    onRecetaClick: (Int) -> Unit,
    onNueva: () -> Unit,
    snackbarHostState: SnackbarHostState,
    modifier: Modifier = Modifier,
    viewModel: RecetasViewModel = viewModel()
) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()
    var menuAbierto by remember { mutableStateOf(false)}

    Scaffold(
        modifier = modifier,
        topBar = {
            TopAppBar(
                title = { Text(stringResource(R.string.app_name)) },
                actions = {
                    Box {
                        IconButton(onClick = { menuAbierto = true }) {
                            Icon(
                                painter = painterResource(R.drawable.ic_more_vert),
                                contentDescription = stringResource(R.string.mas_opciones)
                            )
                        }
                        DropdownMenu(
                            expanded = menuAbierto,
                            onDismissRequest = { menuAbierto = false }
                        ) {
                            DropdownMenuItem(
                                text = { Text(stringResource(R.string.ordenar_nombre)) },
                                onClick = {
                                    menuAbierto = false
                                    viewModel.ordenarPorNombre()
                                }
                            )
                            DropdownMenuItem(
                                text = { Text(stringResource(R.string.ordenar_tiempo)) },
                                onClick = {
                                    menuAbierto = false
                                    viewModel.ordenarPorTiempo()
                                }
                            )
                        }
                    }
                }
            )
        },
        floatingActionButton = {
            FloatingActionButton(onClick = onNueva) {
                Icon(
                    painter = painterResource(R.drawable.ic_add),
                    contentDescription = stringResource(R.string.anadir_receta)
                )
            }
        },
        snackbarHost = { SnackbarHost(snackbarHostState) }
    ) { innerPadding ->
        ListaContenido(
            uiState = uiState,
            onRecetaClick = onRecetaClick,
            onFavoritaClick = { id -> viewModel.alternarFavorita(id) },
            onFiltroTipoClick = { tipo -> viewModel.cambiarFiltroTipo(tipo) },
            onSoloFavoritasClick = { viewModel.alternanSoloFavoritas() },
            modifier = Modifier.padding(innerPadding)
        )
    }
}

@Composable
fun ListaContenido(
    uiState: RecetasUiState,
    onFavoritaClick: (Int) -> Unit,
    onFiltroTipoClick: (TipoPlato?) -> Unit,
    onSoloFavoritasClick: () -> Unit,
    onRecetaClick: (Int) -> Unit,
    modifier: Modifier = Modifier
) {
    Column(modifier = modifier.fillMaxSize()) {
        LazyRow(
            contentPadding = PaddingValues(horizontal = 16.dp, vertical = 8.dp),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            item {
                FilterChip(
                    selected = uiState.soloFavoritas,
                    onClick = onSoloFavoritasClick,
                    label = { Text(stringResource(R.string.filtro_favoritas)) }
                )
            }
            items(TipoPlato.entries) { tipo ->
                FilterChip(
                    selected = uiState.filtroTipo == tipo,
                    onClick = { onFiltroTipoClick(if (uiState.filtroTipo == tipo) null else tipo) },
                    label = { Text(stringResource(tipo.nombre)) }
                )
            }
        }

        LazyVerticalGrid(
            columns = GridCells.Adaptive(minSize = 360.dp),
            modifier = Modifier.weight(1f),
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp),
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            items(
                items = uiState.recetasFiltradas,
                key = { receta -> receta.id }
            ) { receta ->
                TarjetaReceta(
                    receta = receta,
                    onClick = {onRecetaClick(receta.id)},
                    onFavoritaClick = { onFavoritaClick(receta.id) }
                )
            }
        }
    }
}

@PreviewLightDark
@Composable
private fun ListaContenidoPreview() {
    CazuelaTheme {
        Surface {
            ListaContenido(
                uiState = RecetasUiState(),
                onFavoritaClick = {},
                onFiltroTipoClick = {},
                onSoloFavoritasClick = {},
                onRecetaClick = {}
            )
        }
    }
}