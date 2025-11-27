package com.example.myapplication.repository

import com.example.myapplication.data.local.AppDatabase
import com.example.myapplication.data.local.UsuarioEntity
import com.example.myapplication.data.model.Usuario
import android.content.Context

class UsuarioLocalRepository(context: Context) {
    private val db = AppDatabase.getInstance(context)
    private val usuarioDao = db.usuarioDao()

    suspend fun registrar(nombre: String, correo: String, contrasena: String): Usuario? {
        return try {
            // Verificar si el usuario ya existe
            val usuarioExistente = usuarioDao.getUsuarioByCorreo(correo)
            if (usuarioExistente != null) {
                throw Exception("El correo ya está registrado")
            }

            val entity = UsuarioEntity(
                nombre = nombre,
                correo = correo,
                contrasena = contrasena,
                activo = true
            )
            val id = usuarioDao.insertUsuario(entity).toInt()
            Usuario(
                id = id,
                nombre = nombre,
                correo = correo,
                password = contrasena,
                activo = true,
                fechaRegistro = java.sql.Date(System.currentTimeMillis())
            )
        } catch (e: Exception) {
            println("Error al registrar: ${e.message}")
            throw e
        }
    }

    suspend fun login(correo: String, contrasena: String): Usuario? {
        return try {
            // Validar admin hardcodeado
            if (correo == "admin@gmail.com" && contrasena == "admin123") {
                return Usuario(
                    id = 0,
                    nombre = "Admin",
                    correo = "admin@gmail.com",
                    password = "admin123",
                    activo = true,
                    fechaRegistro = java.sql.Date(System.currentTimeMillis())
                )
            }
            
            val entity = usuarioDao.getUsuarioByCorreoAndContrasena(correo, contrasena)
            if (entity != null) {
                Usuario(
                    id = entity.id,
                    nombre = entity.nombre,
                    correo = entity.correo,
                    password = entity.contrasena,
                    activo = entity.activo,
                    fechaRegistro = java.sql.Date(System.currentTimeMillis())
                )
            } else {
                null
            }
        } catch (e: Exception) {
            println("Error al login: ${e.message}")
            null
        }
    }

    suspend fun obtenerPorId(id: Int): Usuario? {
        return try {
            val entity = usuarioDao.getUsuarioById(id)
            if (entity != null) {
                Usuario(
                    id = entity.id,
                    nombre = entity.nombre,
                    correo = entity.correo,
                    password = entity.contrasena,
                    activo = entity.activo,
                    fechaRegistro = java.sql.Date(System.currentTimeMillis())
                )
            } else {
                null
            }
        } catch (e: Exception) {
            println("Error al obtener usuario: ${e.message}")
            null
        }
    }
}
