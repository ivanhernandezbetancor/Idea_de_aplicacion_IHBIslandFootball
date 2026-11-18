package com.example.ihbislandfootball.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.FavoriteBorder
import androidx.compose.material3.Card
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.ihbislandfootball.R
import com.example.ihbislandfootball.viewmodel.CamisetaViewModel

// Catálogo dinámico con LazyColumn (datos de Room). Al pulsar una Card se avisa con onCamisetaClick.
@Composable
fun ListaCamisetasScreen(
    viewModel: CamisetaViewModel,
    onCamisetaClick: (Int) -> Unit = {},
    modifier: Modifier = Modifier
) {
    val camisetas by viewModel.listaCamisetas.collectAsStateWithLifecycle()

    LazyColumn(
        modifier = modifier,
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        items(
            items = camisetas,
            key = { c -> c.id }
        ) { camiseta ->
            Card(
                onClick = { onCamisetaClick(camiseta.id) },
                modifier = Modifier.fillMaxWidth()
            ) {
                Row(
                    modifier = Modifier.padding(12.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Column(modifier = Modifier.weight(1f)) {
                        Text(
                            text = camiseta.equipo,
                            style = MaterialTheme.typography.titleMedium
                        )
                        Text(
                            text = stringResource(
                                R.string.info_camiseta,
                                camiseta.temporada,
                                camiseta.talla,
                                camiseta.estado
                            ),
                            style = MaterialTheme.typography.bodySmall
                        )
                    }
                    IconButton(onClick = { viewModel.conmutarFavorita(camiseta) }) {
                        Icon(
                            imageVector = if (camiseta.esFavorita) Icons.Default.Favorite else Icons.Default.FavoriteBorder,
                            contentDescription = stringResource(R.string.desc_favorito),
                            tint = if (camiseta.esFavorita) Color.Red else Color.Gray
                        )
                    }
                }
            }
        }
    }
}