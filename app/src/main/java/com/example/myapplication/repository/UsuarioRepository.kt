package com.example.myapplication.repository

import com.example.myapplication.data.model.Usuario
import com.example.myapplication.data.model.UsuarioRegistro
import com.example.myapplication.data.remote.RetrofitInstance

interface UsuarioRepository {
    suspend fun registrar(usuario: UsuarioRegistro): Usuario
    suspend fun obtenerPorId(id: Int): Usuario
    suspend fun login(correo: String, password: String): Usuario?
}

class UsuarioRepositoryImpl : UsuarioRepository {
    override suspend fun registrar(usuario: UsuarioRegistro): Usuario {
        return try {
            println("Registrando usuario: ${usuario.nombre}, ${usuario.correo}")
            val response = RetrofitInstance.apiBackend.registrarUsuario(usuario)
            println("Registro exitoso: ${response.id}")
            response
        } catch (e: Exception) {
            println("Error al registrar: ${e.message}")
            e.printStackTrace()
            throw Exception("Error al registrar: ${e.message}")
        }
    }

    override suspend fun obtenerPorId(id: Int): Usuario {
        return RetrofitInstance.apiBackend.getUsuarioById(id)
    }

    override suspend fun login(correo: String, password: String): Usuario? {
        return try {
            println("Intentando login con correo: $correo")
            val usuarios = RetrofitInstance.apiBackend.loginUsuario(correo, password)
            println("Usuarios obtenidos: ${usuarios.size}")
            // Buscar el usuario que coincida con correo y contraseña
            usuarios.find { it.correo == correo && it.password == password }
        } catch (e: Exception) {
            println("Error al login: ${e.message}")
            e.printStackTrace()
            null
        }
    }
}
