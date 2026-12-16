package es.santacatalina.alejandrosayalero.cazuela.navegacion

import kotlinx.serialization.Serializable

@Serializable
object Lista

@Serializable
data class Detalle(val id: Int)
@Serializable
data class Formulario(val id: Int = -1)