package com.example.myapplication.viewmodel

import com.example.myapplication.data.model.Usuario
import com.example.myapplication.repository.UsuarioRepository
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
class UsuarioViewModelTest {

    private val testDispatcher = StandardTestDispatcher()
    private lateinit var repository: UsuarioRepository
    private lateinit var viewModel: UsuarioViewModel

    @BeforeEach
    fun setup() {
        Dispatchers.setMain(testDispatcher)
        repository = mockk()
        viewModel = UsuarioViewModel(repository)
    }

    @AfterEach
    fun tearDown() {
        Dispatchers.resetMain()
    }

    @Test
    fun testRegistroExitoso() = runTest(testDispatcher) {
        val nuevoUsuario = Usuario(
            id = 1,
            nombre = "Juan",
            correo = "juan@example.com",
            password = "pass123",
            activo = true
        )
        coEvery { repository.registrar(any()) } returns nuevoUsuario

        viewModel.registrar(nuevoUsuario)

        assertEquals(nuevoUsuario, viewModel.usuarioActual.value)
        assertTrue(viewModel.registroExitoso.value)
        assertEquals(null, viewModel.error.value)
    }

    @Test
    fun testObtenerUsuarioExitoso() = runTest(testDispatcher) {
        val usuarioEsperado = Usuario(
            id = 1,
            nombre = "Carlos",
            correo = "carlos@example.com",
            password = "pass456",
            activo = true
        )
        coEvery { repository.obtenerPorId(1) } returns usuarioEsperado

        viewModel.obtenerUsuario(1)

        assertNotNull(viewModel.usuarioActual.value)
        assertEquals(usuarioEsperado, viewModel.usuarioActual.value)
    }

    @Test
    fun testRegistroError() = runTest(testDispatcher) {
        val usuario = Usuario(
            nombre = "Test",
            correo = "test@example.com",
            password = "pass"
        )
        val errorMensaje = "Email ya registrado"
        coEvery { repository.registrar(usuario) } throws Exception(errorMensaje)

        viewModel.registrar(usuario)

        assertTrue(viewModel.error.value?.contains("Email") == true)
    }

    @Test
    fun testLogout() = runTest(testDispatcher) {
        val usuario = Usuario(
            id = 1,
            nombre = "Test",
            correo = "test@example.com",
            password = "pass"
        )
        coEvery { repository.registrar(usuario) } returns usuario
        viewModel.registrar(usuario)

        assertEquals(usuario, viewModel.usuarioActual.value)

        viewModel.logout()

        assertEquals(null, viewModel.usuarioActual.value)
        assertEquals(false, viewModel.registroExitoso.value)
    }
}
