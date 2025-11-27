package com.example.myapplication.data.model

import java.sql.Date

data class HistorialCompra(
    val id: Int? = null,
    val usuarioId: Int,
    val items: List<CarritoItem> = emptyList(),
    val total: Double = 0.0,
    val fecha: Date = Date(System.currentTimeMillis()),
    val estado: String = "Completada" // Completada, Pendiente, Cancelada
)
