package com.example.stockpro

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController

@Composable
fun PantallaEdicion(navController: NavController, viewModel: StockViewModel, id: Int) {
    val producto = viewModel.listaProductos.find { it.id == id }

    Column(modifier = Modifier.fillMaxSize().padding(16.dp)) {
        Text("Producto: ${producto?.nombre}", style = MaterialTheme.typography.headlineMedium)
        Text("Stock actual: ${producto?.stockActual}", style = MaterialTheme.typography.headlineSmall)

        Row {
            Button(onClick = { viewModel.actualizarStock(id, 1) }) { Text("+1") }
            Spacer(modifier = Modifier.width(8.dp))
            Button(
                onClick = { viewModel.actualizarStock(id, -1) },
                enabled = (producto?.stockActual ?: 0) > 0
            ) { Text("-1") }
        }
        Button(onClick = { navController.popBackStack() }) { Text("Guardar y Volver") }
    }
}
