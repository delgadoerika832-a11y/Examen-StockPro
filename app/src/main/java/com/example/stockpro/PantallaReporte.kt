package com.example.stockpro

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController

@Composable
fun PantallaReporte(navController: NavController, viewModel: StockViewModel) {
    val total = viewModel.calcularValorTotal()
    val productosCero = viewModel.listaProductos.count { it.stockActual == 0 }

    Column(modifier = Modifier.fillMaxSize().padding(16.dp)) {
        Text("Capital Invertido Total: $$total", style = MaterialTheme.typography.headlineMedium)
        Text("Productos con stock en cero: $productosCero")

        Button(onClick = { navController.popBackStack() }) { Text("Volver al Catálogo") }
    }
}


