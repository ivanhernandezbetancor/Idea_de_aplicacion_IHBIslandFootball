package com.example.ihbislandfootball

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.ihbislandfootball.ui.screens.AppIHBMainScreen
import com.example.ihbislandfootball.ui.theme.IHBIslandFootballTheme
import com.example.ihbislandfootball.viewmodel.CamisetaViewModel
import com.example.ihbislandfootball.viewmodel.CamisetaViewModelFactory

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        // 1. Obtenemos el contenedor global de la aplicación
        val app = application as IHBApplication

        // 2. Creamos la Factory pasándole el repositorio guardado en Application
        val factory = CamisetaViewModelFactory(app.repository)

        setContent {
            IHBIslandFootballTheme {
                // 3. El ViewModel se crea aquí, fuera de las pantallas, y se retiene al rotar
                val viewModel: CamisetaViewModel = viewModel(factory = factory)

                // 4. Se lo pasamos a la pantalla principal
                AppIHBMainScreen(viewModel = viewModel)
            }
        }
    }
}