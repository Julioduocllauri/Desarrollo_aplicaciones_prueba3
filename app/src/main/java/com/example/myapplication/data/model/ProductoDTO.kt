package com.example.myapplication.data.model

data class ProductoDTO(
    val nombre: String,
    val url: String?,
    val precio: Double,
    val descripcion: String,
    val activo: Boolean,
    val destacado: Boolean,
    val stock: Int
) {
    companion object {
        fun fromProducto(producto: Producto): ProductoDTO {
            return ProductoDTO(
                nombre = producto.nombre,
                url = producto.url,
                precio = producto.precio,
                descripcion = producto.descripcion,
                activo = producto.activo ?: true,
                destacado = producto.destacado ?: false,
                stock = producto.stock ?: 0
            )
        }
    }
}

