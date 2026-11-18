package com.example.ihbislandfootball

import android.app.Application
import com.example.ihbislandfootball.model.CamisetaRepository
import com.example.ihbislandfootball.model.local.AppDatabase

// Se crea una sola vez al abrir la app. Aquí viven la base de datos y el repositorio y las Factory los reciben para inyectarlos en los ViewModel.
class IHBApplication : Application() {
    val database by lazy { AppDatabase.getDatabase(this) }
    val repository by lazy { CamisetaRepository(database.camisetaDao()) }
}