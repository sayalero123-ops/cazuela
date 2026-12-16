package es.santacatalina.alejandrosayalero.cazuela.ui

import androidx.lifecycle.ViewModel
import es.santacatalina.alejandrosayalero.cazuela.data.Receta
import es.santacatalina.alejandrosayalero.cazuela.data.RecetasEjemplo
import es.santacatalina.alejandrosayalero.cazuela.data.TipoPlato
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

data class RecetasUiState(
    val recetas: List<Receta> = RecetasEjemplo.recetas,
    val filtroTipo: TipoPlato? = null,
    val soloFavoritas: Boolean = false
) {
    val recetasFiltradas: List<Receta>
        get() = recetas.filter { receta ->
            (filtroTipo == null || receta.tipo == filtroTipo) && (!soloFavoritas || receta.favorita)
        }
}

class RecetasViewModel : ViewModel() {
    private val _uiState = MutableStateFlow(RecetasUiState())
    val uiState: StateFlow<RecetasUiState> = _uiState.asStateFlow()
    private var ultimoBorrado: Receta? = null

    fun alternarFavorita(id: Int) {
        _uiState.update { estado -> estado.copy(
            recetas = estado.recetas.map{ receta ->
                if (receta.id == id) {
                    receta.copy(favorita = !receta.favorita)
                } else {
                    receta
                }
            }
        ) }
    }

    fun cambiarFiltroTipo(tipo: TipoPlato?) {
        _uiState.update { it.copy(filtroTipo = tipo) }
    }
    fun alternanSoloFavoritas() {
        _uiState.update { it.copy(soloFavoritas = !it.soloFavoritas) }
    }

    fun agregarReceta(receta: Receta) {
        _uiState.update { estado ->
            val nuevoId = (estado.recetas.maxOfOrNull {it.id} ?: 0) +1
            estado.copy(recetas = estado.recetas + receta.copy(id = nuevoId))
        }
    }

    fun editarReceta(receta: Receta) {
        _uiState.update { estado ->
            estado.copy(
                recetas = estado.recetas.map { if (it.id == receta.id) receta else it}
            )
        }
    }

    fun borrarReceta(id: Int){
        ultimoBorrado = _uiState.value.recetas.find { it.id == id }
        _uiState.update { estado ->
            estado.copy(recetas = estado.recetas.filterNot {it.id == id})
        }
    }

    fun deshacerBorrado(){
        val receta = ultimoBorrado ?: return
        _uiState.update { it.copy(recetas = it.recetas + receta) }
        ultimoBorrado = null
    }

    fun ordenarPorNombre() {
        _uiState.update { it.copy(recetas = it.recetas.sortedBy { receta -> receta.titulo }) }
    }
    fun ordenarPorTiempo() {
        _uiState.update { it.copy(recetas = it.recetas.sortedBy { receta -> receta.tiempoMin }) }
    }
    fun obtenerReceta(id: Int): Receta? =
        _uiState.value.recetas.find { it.id == id}
}