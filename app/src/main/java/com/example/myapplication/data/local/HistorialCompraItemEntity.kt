package com.example.myapplication.data.local

import androidx.room.Entity
import androidx.room.ForeignKey
import androidx.room.PrimaryKey

@Entity(
    tableName = "historial_compra_items",
    foreignKeys = [
        ForeignKey(
            entity = HistorialCompraEntity::class,
            parentColumns = ["id"],
            childColumns = ["historialCompraId"],
            onDelete = ForeignKey.CASCADE
        )
    ]
)
data class HistorialCompraItemEntity(
    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,
    val historialCompraId: Int,
    val productoId: Int,
    val nombreProducto: String,
    val cantidad: Int,
    val precioUnitario: Double,
    val subtotal: Double
)
