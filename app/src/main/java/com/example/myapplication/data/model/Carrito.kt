package com.example.myapplication.data.model

data class CarritoItem(
    val id: Int? = null,
    val producto: Producto,
    val cantidad: Int = 1,
    val precioUnitario: Double,
    val subtotal: Double = precioUnitario * cantidad
)

data class Carrito(
    val id: Int? = null,
    val items: List<CarritoItem> = emptyList(),
    val total: Double = 0.0
)
