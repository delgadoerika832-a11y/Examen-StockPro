package com.example.stockpro

import androidx.compose.runtime.mutableStateListOf
import androidx.lifecycle.ViewModel

class StockViewModel : ViewModel() {
    // Lista reactiva para que la UI se actualice sola
    val listaProductos = mutableStateListOf(
        Producto(1, "Laptop", "Gamer", 800.0, 10),
        Producto(2, "Mouse", "Inalámbrico", 25.0, 3),
        Producto(3, "Teclado", "Mecánico", 50.0, 8),
        Producto(4, "Monitor", "4K", 300.0, 2),
        Producto(5, "Auriculares", "Bluetooth", 60.0, 0),
        Producto(6, "Webcam", "HD", 40.0, 15)
    )

    // Lógica de negocio (Cálculos en ViewModel, no en la UI)
    fun calcularValorTotal(): Double {
        return listaProductos.sumOf { it.precio * it.stockActual }
    }

    fun obtenerProductosEnRiesgo(): List<Producto> {
        return listaProductos.filter { it.stockActual < 5 }
    }

    fun actualizarStock(id: Int, cantidad: Int) {
        val index = listaProductos.indexOfFirst { it.id == id }
        if (index != -1) {
            val producto = listaProductos[index]
            listaProductos[index] = producto.copy(stockActual = producto.stockActual + cantidad)
        }
    }
}
