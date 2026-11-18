package com.example.ihbislandfootball.viewmodel

import com.example.ihbislandfootball.model.local.CamisetaEntity

// Los tres estados posibles de la pantalla de detalle
sealed interface DetalleUiState {
    object Cargando : DetalleUiState
    data class Exito(val camiseta: CamisetaEntity) : DetalleUiState
    data class Error(val mensaje: String) : DetalleUiState
}