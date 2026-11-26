package com.example.ihbislandfootball.view

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalDrawerSheet
import androidx.compose.material3.NavigationDrawerItem
import androidx.compose.material3.NavigationDrawerItemDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import com.example.ihbislandfootball.R
import com.example.ihbislandfootball.Ruta

// Contenido del menú lateral
@Composable
fun MenuLateral(
    opciones: List<Ruta>,
    rutaActual: String?,
    onOpcionClick: (Ruta) -> Unit
) {
    ModalDrawerSheet {
        Box(modifier = Modifier.fillMaxWidth().padding(24.dp)) {
            Text(
                text = stringResource(R.string.cabecera_drawer),
                style = MaterialTheme.typography.headlineMedium,
                color = MaterialTheme.colorScheme.primary
            )
        }
        HorizontalDivider()
        Spacer(modifier = Modifier.height(12.dp))

        opciones.forEach { ruta ->
            NavigationDrawerItem(
                icon = { Icon(ruta.icon, contentDescription = stringResource(ruta.labelRes)) },
                label = { Text(stringResource(ruta.labelRes)) },
                selected = rutaActual == ruta.path,
                onClick = { onOpcionClick(ruta) },
                modifier = Modifier.padding(NavigationDrawerItemDefaults.ItemPadding)
            )
        }
    }
}