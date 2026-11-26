package com.example.ihbislandfootball.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.ihbislandfootball.model.CamisetaRepository
import com.example.ihbislandfootball.model.local.CamisetaEntity
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

class CamisetaViewModel(private val repository: CamisetaRepository) : ViewModel() {

    // Lista de la colección: el Flow de Room convertido en StateFlow para la UI
    val listaCamisetas: StateFlow<List<CamisetaEntity>> = repository.todasCamisetas
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5000),
            initialValue = emptyList()
        )

    fun agregarCamiseta(
        equipo: String,
        temporada: String,
        talla: String,
        estado: String,
        esFavorita: Boolean
    ) {
        viewModelScope.launch {
            val nueva = CamisetaEntity(
                equipo = equipo,
                temporada = temporada,
                talla = talla,
                estado = estado,
                esFavorita = esFavorita
            )
            repository.insertar(nueva)
            // Room avisa solo del cambio: no hace falta recargar la lista
        }
    }

    fun conmutarFavorita(camiseta: CamisetaEntity) {
        viewModelScope.launch {
            val actualizada = camiseta.copy(esFavorita = !camiseta.esFavorita)
            repository.actualizar(actualizada)
        }
    }
}