package es.santacatalina.alejandrosayalero.cazuela.ui.formulario

import androidx.annotation.DrawableRes
import es.santacatalina.alejandrosayalero.cazuela.data.Receta
import es.santacatalina.alejandrosayalero.cazuela.data.TipoPlato

data class FormularioEstado(
    val titulo: String = "",
    val tiempo: String = "",
    val tipo: TipoPlato = TipoPlato.PRIMERO,
    val dificultad: Int = 3,
    val favorita: Boolean = false,
    val ingredientse: String = "",
    val preparacion: String = ""
)  {
    val tituloValido: Boolean get() = titulo.isNotBlank()
    val tiempoValido: Boolean get() = (tiempo.toIntOrNull() ?: 0) > 0
    val ingredientesValidos: Boolean get() = ingredientse.isNotBlank()
    val preparacionValida: Boolean get() = preparacion.isNotBlank()

    val esValido: Boolean get () = tituloValido && tiempoValido && ingredientesValidos && preparacionValida

    fun aReceta(id: Int, @DrawableRes imagen: Int) = Receta(
        id = id,
        titulo = titulo.trim(),
        tiempoMin = tiempo.toInt(),
        dificultad = dificultad,
        tipo = tipo,
        ingredientes = ingredientse.lines().filter { it.isNotBlank() },
        preparacion = preparacion.lines().filter { it.isNotBlank() },
        imagen = imagen,
        favorita = favorita
    )

    companion object {
        fun desde(receta: Receta) = FormularioEstado(
            titulo = receta.titulo,
            tiempo = receta.tiempoMin.toString(),
            tipo = receta.tipo,
            dificultad = receta.dificultad,
            favorita = receta.favorita,
            ingredientse = receta.ingredientes.joinToString("\n"),
            preparacion = receta.preparacion.joinToString("\n")
        )
    }
}