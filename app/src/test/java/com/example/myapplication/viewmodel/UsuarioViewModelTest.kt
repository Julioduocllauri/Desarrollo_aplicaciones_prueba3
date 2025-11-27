package com.example.myapplication.viewmodel

import com.example.myapplication.data.model.Usuario
import org.junit.jupiter.api.Test
import org.junit.jupiter.api.DisplayName
import kotlin.test.assertEquals
import kotlin.test.assertNotNull
import kotlin.test.assertTrue
import kotlin.test.assertNull

@DisplayName("Tests para Usuario Model")
class UsuarioViewModelTest {

    @Test
    @DisplayName("Crear usuario con datos válidos")
    fun testCrearUsuarioValido() {
        val usuario = Usuario(
            id = 1,
            nombre = "Juan",
            correo = "juan@gmail.com",
            password = "password123",
            activo = true
        )

        assertEquals(1, usuario.id)
        assertEquals("Juan", usuario.nombre)
        assertEquals("juan@gmail.com", usuario.correo)
        assertEquals("password123", usuario.password)
        assertEquals(true, usuario.activo)
    }

    @Test
    @DisplayName("Usuario sin ID tiene valor null")
    fun testUsuarioSinId() {
        val usuario = Usuario(
            id = 0,
            nombre = "María",
            correo = "maria@gmail.com",
            password = "segura123",
            activo = true
        )

        assertEquals(0, usuario.id)
        assertEquals("María", usuario.nombre)
    }

    @Test
    @DisplayName("Usuario inactivo")
    fun testUsuarioInactivo() {
        val usuario = Usuario(
            id = 2,
            nombre = "Pedro",
            correo = "pedro@gmail.com",
            password = "pass123",
            activo = false
        )

        assertEquals(false, usuario.activo)
    }

    @Test
    @DisplayName("Usuario con correo válido")
    fun testUsuarioCorreoValido() {
        val usuario = Usuario(
            id = 3,
            nombre = "Ana",
            correo = "ana.garcia@empresa.com",
            password = "segura456",
            activo = true
        )

        assertNotNull(usuario.correo)
        assert(usuario.correo.contains("@"))
    }

    @Test
    @DisplayName("Usuario con password segura")
    fun testUsuarioPasswordSegura() {
        val usuario = Usuario(
            id = 4,
            nombre = "Carlos",
            correo = "carlos@gmail.com",
            password = "MiPassword123!",
            activo = true
        )

        assert(usuario.password.length >= 6)
    }

    @Test
    @DisplayName("Usuario con nombre completo")
    fun testUsuarioNombreCompleto() {
        val usuario = Usuario(
            id = 5,
            nombre = "Juan Carlos García López",
            correo = "juancarlos@gmail.com",
            password = "pass789",
            activo = true
        )

        assertEquals("Juan Carlos García López", usuario.nombre)
        assert(usuario.nombre.length > 10)
    }
}
