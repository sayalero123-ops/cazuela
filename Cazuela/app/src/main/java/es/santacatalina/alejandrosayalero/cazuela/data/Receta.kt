package es.santacatalina.alejandrosayalero.cazuela.data

import androidx.annotation.DrawableRes

data class Receta(
    val id: Int,
    val titulo: String,
    val tiempoMin: Int,
    val dificultad: Int,
    val tipo: TipoPlato,
    val ingredientes: List<String>,
    val preparacion: List<String>,
    @DrawableRes val imagen: Int,
    val favorita: Boolean = false
)
