package com.example.ihbislandfootball.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.ihbislandfootball.model.local.CamisetaEntity
import com.example.ihbislandfootball.model.CamisetaRepository
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

class DetalleCamisetaViewModel(
    private val repository: CamisetaRepository
) : ViewModel() {

    private val _uiState = MutableStateFlow<DetalleUiState>(DetalleUiState.Cargando)
    val uiState: StateFlow<DetalleUiState> = _uiState.asStateFlow()

    // El mensaje de error llega desde la pantalla (strings.xml) porque el ViewModel no usa stringResource()
    fun cargarDetalleCamiseta(camisetaId: Int, mensajeNoEncontrada: String) {
        viewModelScope.launch {
            _uiState.value = DetalleUiState.Cargando

            // Lectura de la base de datos en segundo plano (el delay simula una carga lenta para ver el estado Cargando)
            val resultado = withContext(Dispatchers.IO) {
                delay(1000)
                repository.obtenerPorId(camisetaId)
            }

            if (resultado != null) {
                _uiState.value = DetalleUiState.Exito(resultado)
            } else {
                _uiState.value = DetalleUiState.Error(mensajeNoEncontrada)
            }
        }
    }

    // onTerminado se ejecuta cuando el borrado ya ha terminado (para volver atrás después)
    fun eliminarCamiseta(camiseta: CamisetaEntity, onTerminado: () -> Unit) {
        viewModelScope.launch {
            repository.eliminar(camiseta)
            onTerminado()
        }
    }
}