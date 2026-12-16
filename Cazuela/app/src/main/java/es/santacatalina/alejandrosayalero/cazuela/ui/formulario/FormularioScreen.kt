package es.santacatalina.alejandrosayalero.cazuela.ui.formulario

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.imePadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.selection.selectable
import androidx.compose.foundation.selection.selectableGroup
import androidx.compose.foundation.selection.toggleable
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.RadioButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Slider
import androidx.compose.material3.Surface
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import es.santacatalina.alejandrosayalero.cazuela.R
import es.santacatalina.alejandrosayalero.cazuela.data.TipoPlato
import es.santacatalina.alejandrosayalero.cazuela.ui.theme.CazuelaTheme
import kotlin.math.roundToInt
import es.santacatalina.alejandrosayalero.cazuela.ui.RecetasViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun FormularioScreen(
    id: Int,
    recetasViewModel: RecetasViewModel,
    onTerminar: () -> Unit,
    onVolver: () -> Unit,
    modifier: Modifier = Modifier,
    formularioViewModel: FormularioViewModel = viewModel()
) {
    val recetaOriginal = if (id == -1) null else recetasViewModel.obtenerReceta(id)
    LaunchedEffect(Unit) {
        formularioViewModel.cargar(recetaOriginal)
    }

    val datos by formularioViewModel.datos.collectAsStateWithLifecycle()

    Scaffold(
        modifier = modifier,
        topBar = {
            TopAppBar(
                title = {
                    Text(
                        stringResource(
                            if (recetaOriginal == null) R.string.titulo_nueva_receta
                            else R.string.titulo_editar_receta
                        )
                    )
                },
                navigationIcon = {
                    IconButton(onClick = onVolver) {
                        Icon(
                            painter = painterResource(R.drawable.ic_arrow_back),
                            contentDescription = stringResource(R.string.volver)
                        )
                    }
                }
            )
        }
    ) { innerPadding ->
        FormularioContenido(
            datos = datos,
            onDatosChange = { nuevos -> formularioViewModel.cambiar(nuevos) },
            onGuardar = {
                if (recetaOriginal == null) {
                    recetasViewModel.agregarReceta(
                        datos.aReceta(id = 0, imagen = R.drawable.ic_receta_sin_foto)
                    )
                } else {
                    recetasViewModel.editarReceta(
                        datos.aReceta(id = recetaOriginal.id, imagen = recetaOriginal.imagen)
                    )
                }
                onTerminar()
            },
            modifier = Modifier.padding(innerPadding)
        )
    }
}

@Composable
fun FormularioContenido(
    datos: FormularioEstado,
    onDatosChange: (FormularioEstado) -> Unit,
    onGuardar: () -> Unit,
    modifier: Modifier = Modifier
) {
    val errorTitulo = datos.titulo.isNotEmpty() && !datos.tituloValido
    val errorTiempo = datos.tiempo.isNotEmpty() && !datos.tiempoValido
    val errorIngredientes = datos.ingredientse.isNotEmpty() && !datos.ingredientesValidos
    val errorPreparacion = datos.preparacion.isNotEmpty() && !datos.preparacionValida

    Column(
        modifier = modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .imePadding()
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        OutlinedTextField(
            value = datos.titulo,
            onValueChange = { onDatosChange(datos.copy(titulo = it)) },
            label = { Text(stringResource(R.string.campo_titulo)) },
            singleLine = true,
            isError = errorTitulo,
            supportingText = { if (errorTitulo) Text(stringResource(R.string.error_titulo)) },
            keyboardOptions = KeyboardOptions(imeAction = ImeAction.Next),
            modifier = Modifier.fillMaxWidth()
        )

        OutlinedTextField(
            value = datos.tiempo,
            onValueChange = { onDatosChange(datos.copy(tiempo = it)) },
            label = { Text(stringResource(R.string.campo_tiempo)) },
            singleLine = true,
            isError = errorTiempo,
            supportingText = { if (errorTiempo) Text(stringResource(R.string.error_tiempo)) },
            keyboardOptions = KeyboardOptions(
                keyboardType = KeyboardType.Number,
                imeAction = ImeAction.Next
            ),
            modifier = Modifier.fillMaxWidth()
        )

        Text(stringResource(R.string.campo_tipo), style = MaterialTheme.typography.titleSmall)
        Column(Modifier.selectableGroup()) {
            TipoPlato.entries.forEach { tipo ->
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    modifier = Modifier
                        .fillMaxWidth()
                        .selectable(
                            selected = datos.tipo == tipo,
                            onClick = { onDatosChange(datos.copy(tipo = tipo)) },
                            role = Role.RadioButton
                        )
                        .padding(vertical = 4.dp)
                ) {
                    RadioButton(selected = datos.tipo == tipo, onClick = null)
                    Spacer(Modifier.width(8.dp))
                    Text(stringResource(tipo.nombre))
                }
            }
        }

        Text(stringResource(R.string.dificultad, datos.dificultad))
        Slider(
            value = datos.dificultad.toFloat(),
            onValueChange = { onDatosChange(datos.copy(dificultad = it.roundToInt())) },
            valueRange = 1f..5f,
            steps = 3
        )

        Row(
            verticalAlignment = Alignment.CenterVertically,
            modifier = Modifier
                .fillMaxWidth()
                .toggleable(
                    value = datos.favorita,
                    onValueChange = { onDatosChange(datos.copy(favorita = it)) },
                    role = Role.Switch
                )
        ) {
            Text(stringResource(R.string.filtro_favoritas), modifier = Modifier.weight(1f))
            Switch(checked = datos.favorita, onCheckedChange = null)
        }

        OutlinedTextField(
            value = datos.ingredientse,
            onValueChange = { onDatosChange(datos.copy(ingredientse = it)) },
            label = { Text(stringResource(R.string.campo_ingredientes)) },
            minLines = 3,
            isError = errorIngredientes,
            supportingText = { if (errorIngredientes) Text(stringResource(R.string.error_vacio)) },
            modifier = Modifier.fillMaxWidth()
        )

        OutlinedTextField(
            value = datos.preparacion,
            onValueChange = { onDatosChange(datos.copy(preparacion = it)) },
            label = { Text(stringResource(R.string.campo_preparacion)) },
            minLines = 3,
            isError = errorPreparacion,
            supportingText = { if (errorPreparacion) Text(stringResource(R.string.error_vacio)) },
            modifier = Modifier.fillMaxWidth()
        )

        Button(
            onClick = onGuardar,
            enabled = datos.esValido,
            modifier = Modifier.fillMaxWidth()
        ) {
            Text(stringResource(R.string.guardar))
        }
    }
}

@Preview(showBackground = true)
@Composable
private fun FormularioVacioPreview() {
    CazuelaTheme {
        Surface {
            FormularioContenido(datos = FormularioEstado(), onDatosChange = {}, onGuardar = {})
        }
    }
}

@Preview(showBackground = true, heightDp = 1200)
@Composable
private fun FormularioErrorPreview() {
    CazuelaTheme {
        Surface {
            FormularioContenido(
                datos = FormularioEstado(titulo = "Tortilla", tiempo = "0"),
                onDatosChange = {},
                onGuardar = {}
            )
        }
    }
}