package com.example.ihbislandfootball.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.Checkbox
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import com.example.ihbislandfootball.R
import com.example.ihbislandfootball.viewmodel.CamisetaViewModel

// Formulario con estado. Con scroll para que quepa también al girar la pantalla.

//Campo de texto reutilizable (State Hoisting): el estado vive en quien lo llama y este componente solo recibe el valor y avisa de los cambios.

@Composable
fun CampoEntrada(valor: String, onCambio: (String) -> Unit, etiqueta: String) {
    OutlinedTextField(
        value = valor,
        onValueChange = onCambio,
        label = { Text(etiqueta) },
        singleLine = true,
        modifier = Modifier.fillMaxWidth()
    )
}

@Composable
fun FormularioScreen(
    viewModel: CamisetaViewModel,
    onCamisetaGuardada: () -> Unit = {},
    modifier: Modifier = Modifier
) {
    var equipo by remember { mutableStateOf("") }
    var temporada by remember { mutableStateOf("") }
    var talla by remember { mutableStateOf("") }
    var estado by remember { mutableStateOf("") }
    var esFavorita by remember { mutableStateOf(false) }

    // Validación: el botón solo se activa con todos los campos de texto rellenos.
    val esFormularioValido = equipo.isNotBlank() &&
            temporada.isNotBlank() &&
            talla.isNotBlank() &&
            estado.isNotBlank()

    Column(
        modifier = modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Text(
            text = stringResource(R.string.formulario_titulo),
            style = MaterialTheme.typography.headlineMedium
        )

        CampoEntrada(
            valor = equipo,
            onCambio = { equipo = it },
            etiqueta = stringResource(R.string.campo_equipo)
        )
        CampoEntrada(
            valor = temporada,
            onCambio = { temporada = it },
            etiqueta = stringResource(R.string.campo_temporada)
        )
        CampoEntrada(
            valor = talla,
            onCambio = { talla = it },
            etiqueta = stringResource(R.string.campo_talla)
        )
        CampoEntrada(
            valor = estado,
            onCambio = { estado = it },
            etiqueta = stringResource(R.string.campo_estado)
        )

        Row(
            verticalAlignment = Alignment.CenterVertically,
            modifier = Modifier.fillMaxWidth()
        ) {
            Checkbox(checked = esFavorita, onCheckedChange = { esFavorita = it })
            Text(text = stringResource(R.string.campo_favorita))
        }

        Spacer(modifier = Modifier.height(8.dp))

        Button(
            onClick = {
                viewModel.agregarCamiseta(
                    equipo = equipo.trim(),
                    temporada = temporada.trim(),
                    talla = talla.trim(),
                    estado = estado.trim(),
                    esFavorita = esFavorita
                )
                equipo = ""
                temporada = ""
                talla = ""
                estado = ""
                esFavorita = false
                onCamisetaGuardada()
            },
            enabled = esFormularioValido,
            modifier = Modifier.fillMaxWidth()
        ) {
            Text(text = stringResource(R.string.btn_guardar))
        }
    }
}