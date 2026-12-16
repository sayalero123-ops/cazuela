package es.santacatalina.alejandrosayalero.cazuela.ui.formulario

import androidx.lifecycle.ViewModel
import es.santacatalina.alejandrosayalero.cazuela.data.Receta
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow

class FormularioViewModel : ViewModel() {
    private val _datos = MutableStateFlow(FormularioEstado())
    val datos: StateFlow<FormularioEstado> = _datos.asStateFlow()

    private var cargado = false

    fun cargar(receta: Receta?) {
        if (cargado) return
        cargado = true
        if (receta != null) {
            _datos.value = FormularioEstado.desde(receta)
        }
    }

    fun cambiar(nuevos: FormularioEstado) {
        _datos.value = nuevos
    }
}