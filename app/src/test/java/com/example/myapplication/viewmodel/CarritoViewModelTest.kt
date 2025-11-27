package com.example.myapplication.viewmodel

import com.example.myapplication.data.model.CarritoItem
import com.example.myapplication.data.model.Producto
import org.junit.jupiter.api.Test
import org.junit.jupiter.api.DisplayName
import kotlin.test.assertEquals
import kotlin.test.assertTrue
import kotlin.test.assertNull

@DisplayName("Tests para CarritoItem Model")
class CarritoViewModelTest {

    @Test
    @DisplayName("Crear item de carrito válido")
    fun testCrearItemCarritoValido() {
        val producto = Producto(
            id = 1,
            nombre = "Laptop",
            precio = 900000.0,
            url = "https://example.com/laptop.jpg"
        )

        val item = CarritoItem(
            id = 1,
            producto = producto,
            cantidad = 1,
            precioUnitario = 900000.0
        )

        assertEquals(1, item.id)
        assertEquals("Laptop", item.producto.nombre)
        assertEquals(1, item.cantidad)
        assertEquals(900000.0, item.precioUnitario)
    }

    @Test
    @DisplayName("Calcular subtotal de un item")
    fun testCalcularSubtotal() {
        val producto = Producto(
            id = 2,
            nombre = "Mouse",
            precio = 50000.0,
            url = "https://example.com/mouse.jpg"
        )

        val item = CarritoItem(
            id = 2,
            producto = producto,
            cantidad = 2,
            precioUnitario = 50000.0
        )

        val subtotal = item.cantidad * item.precioUnitario
        assertEquals(100000.0, subtotal)
    }

    @Test
    @DisplayName("Item con cantidad múltiple")
    fun testItemCantidadMultiple() {
        val producto = Producto(
            id = 3,
            nombre = "Teclado",
            precio = 150000.0,
            url = "https://example.com/keyboard.jpg"
        )

        val item = CarritoItem(
            id = 3,
            producto = producto,
            cantidad = 5,
            precioUnitario = 150000.0
        )

        assertEquals(5, item.cantidad)
        val total = item.cantidad * item.precioUnitario
        assertEquals(750000.0, total)
    }

    @Test
    @DisplayName("Item con cantidad cero")
    fun testItemCantidadCero() {
        val producto = Producto(
            id = 4,
            nombre = "Monitor",
            precio = 400000.0,
            url = "https://example.com/monitor.jpg"
        )

        val item = CarritoItem(
            id = 4,
            producto = producto,
            cantidad = 0,
            precioUnitario = 400000.0
        )

        assertEquals(0, item.cantidad)
        val total = item.cantidad * item.precioUnitario
        assertEquals(0.0, total)
    }

    @Test
    @DisplayName("Item con precio unitario diferente al original")
    fun testItemPrecioModificado() {
        val producto = Producto(
            id = 5,
            nombre = "Cable USB",
            precio = 15000.0,
            url = "https://example.com/cable.jpg"
        )

        // Simulando un descuento
        val item = CarritoItem(
            id = 5,
            producto = producto,
            cantidad = 3,
            precioUnitario = 12000.0 // Precio con descuento
        )

        assertEquals(15000.0, producto.precio)
        assertEquals(12000.0, item.precioUnitario)
        val total = item.cantidad * item.precioUnitario
        assertEquals(36000.0, total)
    }

    @Test
    @DisplayName("Múltiples items en lista")
    fun testListaMultiplesItems() {
        val items = listOf(
            CarritoItem(1, Producto(1, "Laptop", precio = 900000.0, url = "url1"), 1, 900000.0),
            CarritoItem(2, Producto(2, "Mouse", precio = 50000.0, url = "url2"), 2, 50000.0),
            CarritoItem(3, Producto(3, "Teclado", precio = 150000.0, url = "url3"), 1, 150000.0)
        )

        assertEquals(3, items.size)
        val totalCarrito = items.sumOf { it.cantidad * it.precioUnitario }
        assertEquals(1150000.0, totalCarrito)
    }

    @Test
    @DisplayName("Item sin ID (nuevo)")
    fun testItemSinId() {
        val producto = Producto(
            id = 6,
            nombre = "Headphones",
            precio = 200000.0,
            url = "https://example.com/headphones.jpg"
        )

        val item = CarritoItem(
            id = null,
            producto = producto,
            cantidad = 1,
            precioUnitario = 200000.0
        )

        assertTrue(item.id == null)
        assertEquals(200000.0, item.precioUnitario)
    }
}
