package com.example.myapplication.data.model

import com.google.gson.annotations.SerializedName

data class Producto(
    @SerializedName("id")
    val id: Int = 0,
    @SerializedName("nombre")
    val nombre: String = "Producto sin nombre",
    @SerializedName("url")
    val url: String? = null,
    @SerializedName("precio")
    val precio: Double = 0.0,
    @SerializedName("descripcion")
    val descripcion: String = "Sin descripción",
    @SerializedName("activo")
    val activo: Boolean = true,
    @SerializedName("destacado")
    val destacado: Boolean = false,
    @SerializedName("stock")
    val stock: Int = 0,
    @SerializedName("categorias")
    val categoria: String? = null,
    @SerializedName("imagenes")
    val imagenes: ImagenProducto? = null
) {
    fun getImagenUrl(): String {
        // Prioridad: imagenes.imagen.url > url > placeholder
        val imageUrl = imagenes?.imagen?.url ?: url
        return if (imageUrl.isNullOrEmpty()) {
            "https://via.placeholder.com/400x300?text=${nombre}"
        } else {
            imageUrl
        }
    }
}

data class ImagenProducto(
    @SerializedName("id")
    val id: Int = 0,
    @SerializedName("nombre")
    val nombre: String = "",
    @SerializedName("imagen")
    val imagen: ImagenDetalle? = null
)

data class ImagenDetalle(
    @SerializedName("id")
    val id: Int = 0,
    @SerializedName("url")
    val url: String = "",
    @SerializedName("descripcion")
    val descripcion: String = ""
)
