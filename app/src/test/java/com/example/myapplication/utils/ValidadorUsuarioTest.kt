package com.example.myapplication.utils

import org.junit.jupiter.api.Test
import org.junit.jupiter.api.DisplayName
import kotlin.test.assertEquals
import kotlin.test.assertNull

@DisplayName("Tests para ValidadorUsuario")
class ValidadorUsuarioTest {

    @Test
    @DisplayName("Nombre válido no debe tener errores")
    fun testNombreValido() {
        val resultado = ValidadorUsuario.validarNombre("Juan")
        assertNull(resultado)
    }

    @Test
    @DisplayName("Nombre vacío debe retornar error")
    fun testNombreVacio() {
        val resultado = ValidadorUsuario.validarNombre("")
        assertEquals("El nombre no puede estar vacío", resultado)
    }

    @Test
    @DisplayName("Nombre muy corto debe retornar error")
    fun testNombreMuyCorto() {
        val resultado = ValidadorUsuario.validarNombre("Jo")
        assertEquals("El nombre debe tener al menos 3 caracteres", resultado)
    }

    @Test
    @DisplayName("Nombre muy largo debe retornar error")
    fun testNombreMuyLargo() {
        val nombre = "a".repeat(51)
        val resultado = ValidadorUsuario.validarNombre(nombre)
        assertEquals("El nombre no puede tener más de 50 caracteres", resultado)
    }

    @Test
    @DisplayName("Correo válido no debe tener errores")
    fun testCorreoValido() {
        val resultado = ValidadorUsuario.validarCorreo("julio@gmail.com")
        assertNull(resultado)
    }

    @Test
    @DisplayName("Correo vacío debe retornar error")
    fun testCorreoVacio() {
        val resultado = ValidadorUsuario.validarCorreo("")
        assertEquals("El correo no puede estar vacío", resultado)
    }

    @Test
    @DisplayName("Correo sin @ debe retornar error")
    fun testCorreoSinArroba() {
        val resultado = ValidadorUsuario.validarCorreo("juliogmail.com")
        assertEquals("Ingresa un correo válido", resultado)
    }

    @Test
    @DisplayName("Correo sin punto debe retornar error")
    fun testCorreoSinPunto() {
        val resultado = ValidadorUsuario.validarCorreo("julio@gmail")
        assertEquals("Ingresa un correo válido", resultado)
    }

    @Test
    @DisplayName("Contraseña válida no debe tener errores")
    fun testContrasenaValida() {
        val resultado = ValidadorUsuario.validarContrasena("password123")
        assertNull(resultado)
    }

    @Test
    @DisplayName("Contraseña vacía debe retornar error")
    fun testContrasenaVacia() {
        val resultado = ValidadorUsuario.validarContrasena("")
        assertEquals("La contraseña no puede estar vacía", resultado)
    }

    @Test
    @DisplayName("Contraseña muy corta debe retornar error")
    fun testContrasenaMuyCorta() {
        val resultado = ValidadorUsuario.validarContrasena("pass")
        assertEquals("La contraseña debe tener al menos 6 caracteres", resultado)
    }

    @Test
    @DisplayName("Validar registro completo sin errores")
    fun testRegistroValido() {
        val errores = ValidadorUsuario.validarRegistro("Juan", "juan@gmail.com", "password123")
        assert(errores.values.all { it == null })
    }

    @Test
    @DisplayName("Validar registro con errores múltiples")
    fun testRegistroConErrores() {
        val errores = ValidadorUsuario.validarRegistro("", "juliogmail", "pass")
        assert(errores.values.any { it != null })
    }
}
