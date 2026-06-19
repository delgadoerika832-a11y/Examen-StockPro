package com.example.stockpro

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.runtime.Composable
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            // Inicializamos el ViewModel aquí para que sea el mismo en toda la app
            val viewModel: StockViewModel = viewModel()
            StockProApp(viewModel)
        }
    }
}

@Composable
fun StockProApp(viewModel: StockViewModel) {
    val navController = rememberNavController()

    NavHost(navController = navController, startDestination = "pantalla1") {
        composable("pantalla1") {
            PantallaIngreso(navController, viewModel)
        }
        composable("pantalla2/{nombre}") { backStackEntry ->
            val nombre = backStackEntry.arguments?.getString("nombre") ?: ""
            PantallaCatalogo(navController, viewModel, nombre)
        }
        composable("pantalla3/{id}") { backStackEntry ->
            val id = backStackEntry.arguments?.getString("id")?.toIntOrNull() ?: 0
            PantallaEdicion(navController, viewModel, id)
        }
        composable("pantalla4") {
            PantallaReporte(navController, viewModel)
        }
    }
}
