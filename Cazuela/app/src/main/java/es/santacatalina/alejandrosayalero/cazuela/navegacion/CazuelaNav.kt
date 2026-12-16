package es.santacatalina.alejandrosayalero.cazuela.navegacion

import androidx.compose.material3.SnackbarDuration
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.SnackbarResult
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.res.stringResource
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.toRoute
import es.santacatalina.alejandrosayalero.cazuela.R
import es.santacatalina.alejandrosayalero.cazuela.ui.RecetasViewModel
import es.santacatalina.alejandrosayalero.cazuela.ui.detalle.DetalleScreen
import es.santacatalina.alejandrosayalero.cazuela.ui.formulario.FormularioScreen
import es.santacatalina.alejandrosayalero.cazuela.ui.lista.ListaScreen
import kotlinx.coroutines.launch

@Composable
fun CazuelaNav(
    navController: NavHostController = rememberNavController(),
    viewModel: RecetasViewModel = viewModel()
) {
    val snackbarHostState = remember { SnackbarHostState() }
    val scope = rememberCoroutineScope()

    val textoBorrada = stringResource(R.string.aviso_borrada)
    val textoGuardada = stringResource(R.string.aviso_guardada)
    val textoDeshacer = stringResource(R.string.deshacer)

    NavHost(navController = navController, startDestination = Lista) {

        composable<Lista> {
            ListaScreen(
                viewModel = viewModel,
                snackbarHostState = snackbarHostState,
                onRecetaClick = { id -> navController.navigate(Detalle(id)) },
                onNueva = { navController.navigate(Formulario()) }
            )
        }

        composable<Detalle> { entrada ->
            val ruta: Detalle = entrada.toRoute()
            DetalleScreen(
                id = ruta.id,
                viewModel = viewModel,
                onVolver = { navController.navigateUp() },
                onEditar = { navController.navigate(Formulario(ruta.id)) },
                onBorrar = {
                    navController.popBackStack()
                    viewModel.borrarReceta(ruta.id)
                    scope.launch {
                        val resultado = snackbarHostState.showSnackbar(
                            message = textoBorrada,
                            actionLabel = textoDeshacer,
                            duration = SnackbarDuration.Short
                        )
                        if (resultado == SnackbarResult.ActionPerformed) {
                            viewModel.deshacerBorrado()
                        }
                    }
                }
            )
        }

        composable<Formulario> { entrada ->
            val ruta: Formulario = entrada.toRoute()
            FormularioScreen(
                id = ruta.id,
                recetasViewModel = viewModel,
                onVolver = { navController.navigateUp() },
                onTerminar = {
                    navController.popBackStack()
                    scope.launch { snackbarHostState.showSnackbar(textoGuardada) }
                }
            )
        }
    }
}