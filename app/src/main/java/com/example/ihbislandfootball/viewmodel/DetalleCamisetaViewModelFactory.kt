package com.example.ihbislandfootball.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.example.ihbislandfootball.model.CamisetaRepository

class DetalleCamisetaViewModelFactory(
    private val repository: CamisetaRepository
) : ViewModelProvider.Factory {

    @Suppress("UNCHECKED_CAST")
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        if (modelClass.isAssignableFrom(DetalleCamisetaViewModel::class.java)) {
            return DetalleCamisetaViewModel(repository) as T
        }
        throw IllegalArgumentException("Clase ViewModel no conocida: ${modelClass.name}")
    }
}