package es.santacatalina.alejandrosayalero.cazuela.data

import androidx.annotation.StringRes
import es.santacatalina.alejandrosayalero.cazuela.R

enum class TipoPlato (@StringRes val nombre: Int){
    ENTRANTE(R.string.tipo_entrante),
    PRIMERO(R.string.tipo_primero),
    SEGUNDO(R.string.tipo_segundo),
    POSTRE(R.string.tipo_postre),
    BEBIDA(R.string.tipo_bebida)
}