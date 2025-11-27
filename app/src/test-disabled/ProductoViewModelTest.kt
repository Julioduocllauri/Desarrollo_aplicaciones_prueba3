package com.example.myapplication.viewmodel

import com.example.myapplication.data.model.Producto
import com.example.myapplication.repository.ProductoRepository
import io.mockk.coEvery
import io.mockk.mockk
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.test.StandardTestDispatcher
import kotlinx.coroutines.test.runTest
import org.junit.jupiter.api.BeforeEach
import org.junit.jupiter.api.Test
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.test.resetMain
import kotlinx.coroutines.test.setMain
import org.junit.jupiter.api.AfterEach
import kotlin.test.assertEquals
import kotlin.test.assertNotNull
import kotlin.test.assertTrue

@OptIn(ExperimentalCoroutinesApi::class)
class ProductoViewModelTest {

    private val testDispatcher = StandardTestDispatcher()
    private lateinit var repository: ProductoRepository
    private lateinit var viewModel: ProductoViewModel

    @BeforeEach
    fun setup() {
        Dispatchers.setMain(testDispatcher)
        repository = mockk()
        viewModel = ProductoViewModel(repository)
    }

    @AfterEach
    fun tearDown() {
        Dispatchers.resetMain()
    }

    @Test
    fun testObtenerProductosExitoso() = runTest(testDispatcher) {
        val productosEsperados = listOf(
            Producto(1, "Producto 1", "Descripción 1", 99.99, "http://image.jpg", "Electrónica", stock = 10),
            Producto(2, "Producto 2", "Descripción 2", 49.99, "http://image2.jpg", "Ropa", stock = 5)
        )
        coEvery { repository.obtenerTodosProductos() } returns productosEsperados

        viewModel.obtenerProductos()

        assertEquals(productosEsperados, viewModel.listaProductos.value)
        assertEquals(null, viewModel.error.value)
    }

    @Test
    fun testObtenerProductosPorIdExitoso() = runTest(testDispatcher) {
        val productoEsperado = Producto(
            1, "Producto Test", "Descripción", 199.99, "http://image.jpg", "Electrónica", stock = 15
        )
        coEvery { repository.obtenerProductoPorId(1) } returns productoEsperado

        viewModel.obtenerProductoPorId(1)

        assertNotNull(viewModel.productoDetalle.value)
        assertEquals(productoEsperado, viewModel.productoDetalle.value)
    }

    @Test
    fun testObtenerProductosError() = runTest(testDispatcher) {
        val errorMensaje = "Error de conexión"
        coEvery { repository.obtenerTodosProductos() } throws Exception(errorMensaje)

        viewModel.obtenerProductos()

        assertTrue(viewModel.error.value?.contains("Error") == true)
    }

    @Test
    fun testLoadingState() = runTest(testDispatcher) {
        coEvery { repository.obtenerTodosProductos() } returns emptyList()

        assertEquals(false, viewModel.isLoading.value)
    }
}
