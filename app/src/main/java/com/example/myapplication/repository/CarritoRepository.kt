package com.example.myapplication.repository

import com.example.myapplication.data.model.CarritoItem

interface CarritoRepository {
    suspend fun obtenerItems(): List<CarritoItem>
    suspend fun agregarItem(item: CarritoItem): CarritoItem
    suspend fun eliminarItem(itemId: Int)
    suspend fun eliminarItemPorProductoId(productoId: Int)
    suspend fun actualizarItem(item: CarritoItem): CarritoItem
    suspend fun limpiarCarrito()
    suspend fun calcularTotal(): Double
}

class CarritoRepositoryImpl : CarritoRepository {
    private val items = mutableListOf<CarritoItem>()

    override suspend fun obtenerItems(): List<CarritoItem> {
        return items.toList()
    }

    override suspend fun agregarItem(item: CarritoItem): CarritoItem {
        val existente = items.find { it.producto.id == item.producto.id }
        return if (existente != null) {
            val actualizado = existente.copy(cantidad = existente.cantidad + item.cantidad)
            val indice = items.indexOf(existente)
            items[indice] = actualizado
            actualizado
        } else {
            items.add(item)
            item
        }
    }

    override suspend fun eliminarItem(itemId: Int) {
        items.removeAll { it.id == itemId }
    }

    override suspend fun eliminarItemPorProductoId(productoId: Int) {
        items.removeAll { it.producto.id == productoId }
    }

    override suspend fun actualizarItem(item: CarritoItem): CarritoItem {
        val indice = items.indexOfFirst { it.id == item.id }
        return if (indice != -1) {
            items[indice] = item
            item
        } else {
            item
        }
    }

    override suspend fun limpiarCarrito() {
        items.clear()
    }

    override suspend fun calcularTotal(): Double {
        return items.sumOf { it.subtotal }
    }
}
