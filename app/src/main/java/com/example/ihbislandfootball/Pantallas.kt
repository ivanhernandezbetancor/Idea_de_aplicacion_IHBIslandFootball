package com.example.ihbislandfootball

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.ihbislandfootball.model.local.CamisetaEntity
import com.example.ihbislandfootball.viewmodel.DetalleCamisetaViewModel
import com.example.ihbislandfootball.viewmodel.DetalleUiState

// Inicio: perfil del usuario. El avatar se calcula según el espacio disponible
// y la pantalla hace scroll, así no se rompe al girar el móvil.
@Composable
fun PantallaInicio() {
    BoxWithConstraints(
        modifier = Modifier
            .fillMaxSize()
            .background(Color.Black)
    ) {
        val tamanoAvatar = minOf(maxWidth * 0.6f, maxHeight * 0.5f)

        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
                .heightIn(min = maxHeight)
                .padding(24.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(16.dp, Alignment.CenterVertically)
        ) {
            Image(
                painter = painterResource(id = R.drawable.user_avatar),
                contentDescription = stringResource(R.string.avatar_desc),
                modifier = Modifier
                    .size(tamanoAvatar)
                    .clip(CircleShape)
                    .border(4.dp, colorResource(R.color.ihb_gold), CircleShape)
            )
            Text(
                text = stringResource(R.string.perfil_nombre),
                style = MaterialTheme.typography.headlineSmall,
                color = Color.White,
                fontWeight = FontWeight.Bold
            )
        }
    }
}

// Detalle de una camiseta. Recibe el id por la ruta y no conoce el NavController.
@Composable
fun PantallaDetalleScreen(
    camisetaId: Int,
    viewModel: DetalleCamisetaViewModel,
    onVolver: () -> Unit,
    modifier: Modifier = Modifier
) {
    val mensajeNoEncontrada = stringResource(R.string.detalle_no_encontrada)

    // Carga una sola vez al entrar en la pantalla (o si cambia el id)
    LaunchedEffect(camisetaId) {
        viewModel.cargarDetalleCamiseta(camisetaId, mensajeNoEncontrada)
    }
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()

    Column(
        modifier = modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(16.dp)
    ) {
        Button(onClick = onVolver) {
            Text(text = stringResource(R.string.btn_volver))
        }
        Spacer(modifier = Modifier.height(16.dp))

        when (val state = uiState) {
            is DetalleUiState.Cargando -> DetalleCargando()
            is DetalleUiState.Exito -> {
                DetalleTarjeta(state.camiseta)
                Spacer(modifier = Modifier.height(16.dp))
                Button(
                    onClick = { viewModel.eliminarCamiseta(state.camiseta, onVolver) },
                    colors = ButtonDefaults.buttonColors(
                        containerColor = MaterialTheme.colorScheme.error
                    ),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text(text = stringResource(R.string.btn_eliminar))
                }
            }
            is DetalleUiState.Error -> Text(
                text = state.mensaje,
                color = MaterialTheme.colorScheme.error
            )
        }
    }
}

// Estado Cargando: indicador de progreso con su texto
@Composable
private fun DetalleCargando() {
    Box(modifier = Modifier.fillMaxWidth(), contentAlignment = Alignment.Center) {
        Column(horizontalAlignment = Alignment.CenterHorizontally) {
            CircularProgressIndicator()
            Spacer(modifier = Modifier.height(8.dp))
            Text(text = stringResource(R.string.detalle_cargando))
        }
    }
}

// Estado Exito: tarjeta con los datos de la camiseta
@Composable
private fun DetalleTarjeta(camiseta: CamisetaEntity) {
    Card(modifier = Modifier.fillMaxWidth()) {
        Row(
            modifier = Modifier.padding(16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Column(
                modifier = Modifier.weight(1f),
                verticalArrangement = Arrangement.spacedBy(4.dp)
            ) {
                Text(text = camiseta.equipo, style = MaterialTheme.typography.headlineMedium)
                Text(
                    text = stringResource(R.string.detalle_temporada, camiseta.temporada),
                    style = MaterialTheme.typography.bodyLarge
                )
                Text(
                    text = stringResource(R.string.detalle_talla, camiseta.talla),
                    style = MaterialTheme.typography.bodyMedium
                )
                Text(
                    text = stringResource(R.string.detalle_estado, camiseta.estado),
                    style = MaterialTheme.typography.bodyMedium
                )
                Text(
                    text = if (camiseta.esFavorita) {
                        stringResource(R.string.detalle_favorita)
                    } else {
                        stringResource(R.string.detalle_no_favorita)
                    },
                    style = MaterialTheme.typography.bodySmall
                )
            }
            // Imagen fija a la derecha (res/drawable/camiseta_barcelona.png)
            Image(
                painter = painterResource(id = R.drawable.camiseta_barcelona),
                contentDescription = stringResource(R.string.camiseta_img_desc),
                modifier = Modifier.size(110.dp)
            )
        }
    }
}