package com.example.myapplication.data.local

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query

@Dao
interface CompraDao {
    @Insert
    suspend fun insertarCompra(compra: CompraEntity): Long

    @Query("SELECT * FROM compras WHERE usuarioId = :usuarioId ORDER BY fecha DESC")
    suspend fun obtenerComprasPorUsuario(usuarioId: Int): List<CompraEntity>

    @Query("SELECT * FROM compras ORDER BY fecha DESC")
    suspend fun obtenerTodosLasCompras(): List<CompraEntity>

    @Query("SELECT * FROM compras WHERE id = :id")
    suspend fun obtenerCompraPorId(id: Int): CompraEntity?
}
