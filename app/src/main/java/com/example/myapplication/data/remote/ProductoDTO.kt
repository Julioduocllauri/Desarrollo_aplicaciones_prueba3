package com.example.myapplication.data.remote

import com.google.gson.annotations.SerializedName

data class ProductoDTO(
    @SerializedName("nombre")
    val nombre: String = "",
    @SerializedName("descripcion")
    val descripcion: String = "",
    @SerializedName("url")
    val url: String? = null,
    @SerializedName("precio")
    val precio: Double = 0.0,
    @SerializedName("stock")
    val stock: Int = 0,
    @SerializedName("activo")
    val activo: Boolean = true,
    @SerializedName("destacado")
    val destacado: Boolean = false,
    @SerializedName("urlImagen")
    val urlImagen: String? = null,
    @SerializedName("categoria")
    val categoria: String? = null
)

