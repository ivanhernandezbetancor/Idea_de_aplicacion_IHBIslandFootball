package com.example.ihbislandfootball.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.example.ihbislandfootball.model.CamisetaRepository

// Android no sabe crear un ViewModel con parámetros: esta Factory le entrega el repositorio
class CamisetaViewModelFactory(
    private val repository: CamisetaRepository
) : ViewModelProvider.Factory {

    @Suppress("UNCHECKED_CAST")
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        if (modelClass.isAssignableFrom(CamisetaViewModel::class.java)) {
            return CamisetaViewModel(repository) as T
        }
        throw IllegalArgumentException("Clase ViewModel no conocida: ${modelClass.name}")
    }
}