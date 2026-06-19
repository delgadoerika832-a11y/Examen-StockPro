package com.example.stockpro

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController

@Composable
fun PantallaCatalogo(navController: NavController, viewModel: StockViewModel, nombre: String) {
    Column(modifier = Modifier.fillMaxSize().padding(16.dp)) {
        Text("Operario: $nombre", style = MaterialTheme.typography.titleLarge)

        LazyColumn {
            items(viewModel.listaProductos) { producto ->
                Card(modifier = Modifier.fillMaxWidth().padding(8.dp),
                    onClick = { navController.navigate("pantalla3/${producto.id}") }) {
                    Column(modifier = Modifier.padding(16.dp)) {
                        Text(producto.nombre)
                        Text("Stock: ${producto.stockActual}",
                            color = if (producto.stockActual < 5) Color.Red else Color.Black)
                    }
                }
            }
        }
        Button(onClick = { navController.navigate("pantalla4") }) { Text("Ver Reporte") }
    }
}

