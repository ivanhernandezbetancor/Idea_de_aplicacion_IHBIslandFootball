package com.example.ihbislandfootball.ui.screens

import androidx.compose.foundation.layout.padding
import androidx.compose.material3.DrawerValue
import androidx.compose.material3.ModalNavigationDrawer
import androidx.compose.material3.Scaffold
import androidx.compose.material3.rememberDrawerState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Modifier
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.example.ihbislandfootball.Ruta
import com.example.ihbislandfootball.view.BarraInferior
import com.example.ihbislandfootball.view.BarraSuperior
import com.example.ihbislandfootball.view.MenuLateral
import com.example.ihbislandfootball.navigation.NavegacionApp
import com.example.ihbislandfootball.viewmodel.CamisetaViewModel
import kotlinx.coroutines.launch

// Pantalla principal: ModalNavigationDrawer (menú hamburguesa) + Scaffold con TopAppBar y BottomBar
@Composable
fun AppIHBMainScreen(viewModel: CamisetaViewModel) {
    val navController = rememberNavController()

    // Estado del Drawer (abierto / cerrado) y scope para animar su apertura y cierre
    val drawerState = rememberDrawerState(initialValue = DrawerValue.Closed)
    val coroutineScope = rememberCoroutineScope()

    // Observamos la ruta actual del BackStack
    val navBackStackEntry by navController.currentBackStackEntryAsState()
    val rutaActual = navBackStackEntry?.destination?.route

    // Destinos del menú lateral y de la barra inferior (el detalle solo se alcanza desde la colección)
    val opcionesMenu = listOf(Ruta.Inicio, Ruta.Listado, Ruta.Formulario)

    // Navegar a una opción sin apilar copias de la misma pantalla
    val navegarA: (Ruta) -> Unit = { ruta ->
        if (rutaActual != ruta.path) {
            navController.navigate(ruta.path) {
                popUpTo(navController.graph.startDestinationId) { saveState = true }
                launchSingleTop = true
                restoreState = true
            }
        }
    }

    ModalNavigationDrawer(
        drawerState = drawerState,
        drawerContent = {
            MenuLateral(
                opciones = opcionesMenu,
                rutaActual = rutaActual,
                onOpcionClick = { ruta ->
                    coroutineScope.launch { drawerState.close() }
                    navegarA(ruta)
                }
            )
        }
    ) {
        Scaffold(
            topBar = {
                BarraSuperior(onMenuClick = { coroutineScope.launch { drawerState.open() } })
            },
            bottomBar = {
                BarraInferior(opciones = opcionesMenu, rutaActual = rutaActual, onOpcionClick = navegarA)
            }
        ) { innerPadding ->
            // Es obligatorio aplicar innerPadding al NavHost para no superponer vistas
            NavegacionApp(
                navController = navController,
                camisetaViewModel = viewModel,
                modifier = Modifier.padding(innerPadding)
            )
        }
    }
}