package com.example.myapplication.data.local

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query

@Dao
interface HistorialCompraDao {
    
    @Insert
    suspend fun insertarCompra(compra: HistorialCompraEntity): Long
    
    @Insert
    suspend fun insertarItems(items: List<HistorialCompraItemEntity>)
    
    @Query("SELECT * FROM historial_compras WHERE usuarioId = :usuarioId ORDER BY fecha DESC")
    suspend fun obtenerComprasPorUsuario(usuarioId: Int): List<HistorialCompraEntity>
    
    @Query("SELECT * FROM historial_compra_items WHERE historialCompraId = :compraId")
    suspend fun obtenerItemsDeCompra(compraId: Int): List<HistorialCompraItemEntity>
    
    @Query("SELECT * FROM historial_compras WHERE id = :compraId")
    suspend fun obtenerCompraPorId(compraId: Int): HistorialCompraEntity?
}
