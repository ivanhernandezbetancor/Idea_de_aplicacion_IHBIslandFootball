package com.example.ihbislandfootball.view

import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.res.stringResource
import com.example.ihbislandfootball.R
import com.example.ihbislandfootball.Ruta

// Barra de navegación inferior
@Composable
fun BarraInferior(
    opciones: List<Ruta>,
    rutaActual: String?,
    onOpcionClick: (Ruta) -> Unit
) {
    NavigationBar {
        opciones.forEach { ruta ->
            NavigationBarItem(
                selected = rutaActual == ruta.path,
                onClick = { onOpcionClick(ruta) },
                icon = { Icon(ruta.icon, contentDescription = stringResource(ruta.labelRes)) },
                label = { Text(stringResource(ruta.labelRes)) }
            )
        }
    }
}