package com.example.ihbislandfootball.navigation

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.navArgument
import com.example.ihbislandfootball.IHBApplication
import com.example.ihbislandfootball.Ruta
import com.example.ihbislandfootball.ui.screens.FormularioScreen
import com.example.ihbislandfootball.ui.screens.ListaCamisetasScreen
import com.example.ihbislandfootball.PantallaDetalleScreen
import com.example.ihbislandfootball.PantallaInicio
import com.example.ihbislandfootball.viewmodel.CamisetaViewModel
import com.example.ihbislandfootball.viewmodel.DetalleCamisetaViewModel
import com.example.ihbislandfootball.viewmodel.DetalleCamisetaViewModelFactory

// NavHost con las rutas de la app
@Composable
fun NavegacionApp(
    navController: NavHostController,
    camisetaViewModel: CamisetaViewModel,
    modifier: Modifier = Modifier
) {
    NavHost(
        navController = navController,
        startDestination = Ruta.Inicio.path,
        modifier = modifier
    ) {
        composable(Ruta.Inicio.path) {
            PantallaInicio()
        }

        // Listado: recibe una lambda y es el NavHost quien navega (Event Hoisting)
        composable(Ruta.Listado.path) {
            ListaCamisetasScreen(
                viewModel = camisetaViewModel,
                onCamisetaClick = { camisetaId ->
                    navController.navigate(Ruta.Detalle.crearRuta(camisetaId))
                }
            )
        }

        composable(Ruta.Formulario.path) {
            FormularioScreen(
                viewModel = camisetaViewModel,
                onCamisetaGuardada = {
                    navController.navigate(Ruta.Listado.path) {
                        popUpTo(navController.graph.startDestinationId)
                        launchSingleTop = true
                    }
                }
            )
        }

        // Detalle: lee el argumento camisetaId y crea su ViewModel con la Factory
        composable(
            route = Ruta.Detalle.path,
            arguments = listOf(navArgument("camisetaId") { type = NavType.IntType })
        ) { backStackEntry ->
            val id = backStackEntry.arguments?.getInt("camisetaId") ?: 0
            val app = LocalContext.current.applicationContext as IHBApplication
            val detalleViewModel: DetalleCamisetaViewModel = viewModel(
                factory = DetalleCamisetaViewModelFactory(app.repository)
            )
            PantallaDetalleScreen(
                camisetaId = id,
                viewModel = detalleViewModel,
                onVolver = { navController.popBackStack() }
            )
        }
    }
}
