package com.example.stockpro

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController

@Composable
fun PantallaIngreso(navController: NavController, viewModel: StockViewModel) {
    var nombre by remember { mutableStateOf("") }

    Column(
        modifier = Modifier.fillMaxSize().padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text("Bienvenido a StockPro", style = MaterialTheme.typography.headlineMedium)

        TextField(
            value = nombre,
            onValueChange = { nombre = it },
            label = { Text("Nombre del operario") }
        )

        Spacer(modifier = Modifier.height(16.dp))

        Button(
            onClick = { navController.navigate("pantalla2/$nombre") },
            enabled = nombre.length >= 3 // Validación del examen
        ) {
            Text("Ingresar al Sistema")
        }
    }
}



