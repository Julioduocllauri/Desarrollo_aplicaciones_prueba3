package com.example.myapplication.data.model

import com.google.gson.annotations.SerializedName
import java.sql.Date
import java.text.SimpleDateFormat
import java.util.*

data class Usuario(
    val id: Int? = null,
    val nombre: String = "",
    val correo: String = "",
    @SerializedName("contrasena")
    val password: String = "",
    val activo: Boolean = true,
    @SerializedName("fechaRegistro")
    val fechaRegistro: Date = Date(System.currentTimeMillis()),
    val rol: Rol? = null,
    val lista: Lista? = null
)

data class Rol(
    val id: Int? = null,
    val nombre: String? = null
)

data class Lista(
    val id: Int? = null,
    val nombre: String? = null
)

data class LoginRequest(
    val correo: String,
    val contrasena: String
)

data class LoginResponse(
    val id: Int,
    val nombre: String,
    val correo: String,
    val token: String? = null,
    val activo: Boolean
)
