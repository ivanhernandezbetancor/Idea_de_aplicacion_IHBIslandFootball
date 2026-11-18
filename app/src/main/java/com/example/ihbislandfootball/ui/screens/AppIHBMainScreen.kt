package com.example.ihbislandfootball.ui.screens

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Menu
import androidx.compose.material3.DrawerValue
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalDrawerSheet
import androidx.compose.material3.ModalNavigationDrawer
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationDrawerItem
import androidx.compose.material3.NavigationDrawerItemDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.material3.rememberDrawerState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.ihbislandfootball.IHBApplication
import com.example.ihbislandfootball.PantallaDetalleScreen
import com.example.ihbislandfootball.PantallaInicio
import com.example.ihbislandfootball.R
import com.example.ihbislandfootball.navigation.Ruta
import com.example.ihbislandfootball.viewmodel.CamisetaViewModel
import com.example.ihbislandfootball.viewmodel.DetalleCamisetaViewModel
import com.example.ihbislandfootball.viewmodel.DetalleCamisetaViewModelFactory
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

// Contenido del menú lateral
@Composable
private fun MenuLateral(
    opciones: List<Ruta>,
    rutaActual: String?,
    onOpcionClick: (Ruta) -> Unit
) {
    ModalDrawerSheet {
        Box(modifier = Modifier.fillMaxWidth().padding(24.dp)) {
            Text(
                text = stringResource(R.string.cabecera_drawer),
                style = MaterialTheme.typography.headlineMedium,
                color = MaterialTheme.colorScheme.primary
            )
        }
        HorizontalDivider()
        Spacer(modifier = Modifier.height(12.dp))

        opciones.forEach { ruta ->
            NavigationDrawerItem(
                icon = { Icon(ruta.icon, contentDescription = stringResource(ruta.labelRes)) },
                label = { Text(stringResource(ruta.labelRes)) },
                selected = rutaActual == ruta.path,
                onClick = { onOpcionClick(ruta) },
                modifier = Modifier.padding(NavigationDrawerItemDefaults.ItemPadding)
            )
        }
    }
}

// Barra superior con el botón de hamburguesa
@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun BarraSuperior(onMenuClick: () -> Unit) {
    TopAppBar(
        title = { Text(stringResource(R.string.app_name)) },
        navigationIcon = {
            IconButton(onClick = onMenuClick) {
                Icon(Icons.Default.Menu, contentDescription = stringResource(R.string.abrir_menu))
            }
        },
        colors = TopAppBarDefaults.topAppBarColors(
            containerColor = colorResource(R.color.ihb_gold).copy(alpha = 0.85f),
            titleContentColor = Color.Black,
            navigationIconContentColor = Color.Black
        )
    )
}

// Barra de navegación inferior
@Composable
private fun BarraInferior(
    opciones: List<Ruta>,
    rutaActual: String?,
    onOpcionClick: (Ruta) -> Unit
) {
    NavigationBar {
        opciones.forEach { ruta ->
            NavigationBarItem(
                selected = rutaActual == ruta.path,
                onClick = { onOpcionClick(ruta) },
                icon = { Icon(ruta.icon, contentDescription = stringResource(ruta.labelRes)) },
                label = { Text(stringResource(ruta.labelRes)) }
            )
        }
    }
}

// NavHost con las rutas de la app
@Composable
private fun NavegacionApp(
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
