package com.example.myapplication.data.model

import com.google.gson.annotations.SerializedName

data class UsuarioRegistro(
    val nombre: String,
    val correo: String,
    @SerializedName("contrasena")
    val contrasena: String,
    val activo: Boolean = true
)
