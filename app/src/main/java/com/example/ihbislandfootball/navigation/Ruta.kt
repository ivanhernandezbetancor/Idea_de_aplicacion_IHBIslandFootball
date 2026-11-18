package com.example.ihbislandfootball.navigation

import androidx.annotation.StringRes
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Info
import androidx.compose.material.icons.filled.List
import androidx.compose.ui.graphics.vector.ImageVector
import com.example.ihbislandfootball.R

// Destinos de la app: ruta (path), texto (desde strings.xml) e icono.
sealed class Ruta(val path: String, @StringRes val labelRes: Int, val icon: ImageVector) {
    object Inicio : Ruta("inicio", R.string.ruta_inicio, Icons.Filled.Home)
    object Listado : Ruta("listado", R.string.ruta_listado, Icons.Filled.List)
    object Formulario : Ruta("alta", R.string.ruta_anadir, Icons.Filled.Add)

    // Ruta con parámetro: el marcador {camisetaId} se sustituye por el id real
    object Detalle : Ruta("detalle/{camisetaId}", R.string.ruta_detalle, Icons.Filled.Info) {
        fun crearRuta(camisetaId: Int) = "detalle/$camisetaId"
    }
}