package com.example.myapplication.utils

object ValidadorUsuario {
    
    fun validarNombre(nombre: String): String? {
        return when {
            nombre.isEmpty() -> "El nombre no puede estar vacío"
            nombre.length < 3 -> "El nombre debe tener al menos 3 caracteres"
            nombre.length > 50 -> "El nombre no puede tener más de 50 caracteres"
            else -> null
        }
    }
    
    fun validarCorreo(correo: String): String? {
        return when {
            correo.isEmpty() -> "El correo no puede estar vacío"
            !correo.contains("@") -> "Ingresa un correo válido"
            !correo.contains(".") -> "Ingresa un correo válido"
            correo.length > 50 -> "El correo es muy largo"
            else -> null
        }
    }
    
    fun validarContrasena(contrasena: String): String? {
        return when {
            contrasena.isEmpty() -> "La contraseña no puede estar vacía"
            contrasena.length < 6 -> "La contraseña debe tener al menos 6 caracteres"
            contrasena.length > 100 -> "La contraseña es muy larga"
            else -> null
        }
    }
    
    fun validarRegistro(nombre: String, correo: String, contrasena: String): Map<String, String?> {
        return mapOf(
            "nombre" to validarNombre(nombre),
            "correo" to validarCorreo(correo),
            "contrasena" to validarContrasena(contrasena)
        )
    }
    
    fun validarLogin(correo: String, contrasena: String): Map<String, String?> {
        return mapOf(
            "correo" to validarCorreo(correo),
            "contrasena" to validarContrasena(contrasena)
        )
    }
}
