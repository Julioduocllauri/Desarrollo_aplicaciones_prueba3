package com.example.myapplication.data.local

import androidx.room.Entity
import androidx.room.PrimaryKey
import java.sql.Date

@Entity(tableName = "compras")
data class CompraEntity(
    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,
    val usuarioId: Int,
    val total: Double,
    val estado: String = "Completada",
    val fecha: Long = System.currentTimeMillis(),
    val itemsJson: String = "" // Guardaremos los items en JSON
)
