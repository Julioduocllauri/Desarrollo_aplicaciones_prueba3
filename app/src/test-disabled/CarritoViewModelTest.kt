package com.example.myapplication.viewmodel

import com.example.myapplication.data.model.CarritoItem
import com.example.myapplication.data.model.Producto
import com.example.myapplication.repository.CarritoRepository
import io.mockk.coEvery
import io.mockk.mockk
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.test.StandardTestDispatcher
import kotlinx.coroutines.test.runTest
import org.junit.jupiter.api.BeforeEach
import org.junit.jupiter.api.Test
import org.junit.jupiter.api.AfterEach
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.test.resetMain
import kotlinx.coroutines.test.setMain
import kotlin.test.assertEquals
import kotlin.test.assertTrue

@OptIn(ExperimentalCoroutinesApi::class)
class CarritoViewModelTest {

    private val testDispatcher = StandardTestDispatcher()
    private lateinit var repository: CarritoRepository
    private lateinit var viewModel: CarritoViewModel

    @BeforeEach
    fun setup() {
        Dispatchers.setMain(testDispatcher)
        repository = mockk()
        viewModel = CarritoViewModel(repository)
    }

    @AfterEach
    fun tearDown() {
        Dispatchers.resetMain()
    }

    @Test
    fun testCargarItems() = runTest(testDispatcher) {
        val producto = Producto(1, "Test", "Desc", 99.99, "http://img.jpg")
        val items = listOf(CarritoItem(1, producto, 2, 99.99, 199.98))
        
        coEvery { repository.obtenerItems() } returns items
        coEvery { repository.calcularTotal() } returns 199.98

        viewModel.cargarItems()

        assertEquals(items, viewModel.items.value)
        assertEquals(199.98, viewModel.total.value)
    }

    @Test
    fun testAgregarAlCarrito() = runTest(testDispatcher) {
        val producto = Producto(1, "Test", "Desc", 99.99, "http://img.jpg")
        val item = CarritoItem(1, producto, 1, 99.99, 99.99)
        
        coEvery { repository.agregarItem(item) } returns item
        coEvery { repository.obtenerItems() } returns listOf(item)
        coEvery { repository.calcularTotal() } returns 99.99

        viewModel.agregarAlCarrito(item)

        assertTrue(viewModel.items.value.contains(item))
        assertEquals(99.99, viewModel.total.value)
    }

    @Test
    fun testEliminarDelCarrito() = runTest(testDispatcher) {
        coEvery { repository.eliminarItem(1) } returns Unit
        coEvery { repository.obtenerItems() } returns emptyList()
        coEvery { repository.calcularTotal() } returns 0.0

        viewModel.eliminarDelCarrito(1)

        assertEquals(emptyList(), viewModel.items.value)
        assertEquals(0.0, viewModel.total.value)
    }

    @Test
    fun testLimpiarCarrito() = runTest(testDispatcher) {
        coEvery { repository.limpiarCarrito() } returns Unit
        coEvery { repository.obtenerItems() } returns emptyList()
        coEvery { repository.calcularTotal() } returns 0.0

        viewModel.limpiar()

        assertEquals(emptyList(), viewModel.items.value)
        assertEquals(0.0, viewModel.total.value)
    }
}
