package com.example.myapplication.repository

import android.content.Context
import com.example.myapplication.data.local.AppDatabase
import com.example.myapplication.data.local.HistorialCompraEntity
import com.example.myapplication.data.local.HistorialCompraItemEntity
import com.example.myapplication.data.model.CarritoItem
import com.example.myapplication.data.model.HistorialCompra
import java.sql.Date

class HistorialCompraRepository(context: Context) {
    private val db = AppDatabase.getInstance(context)
    private val dao = db.historialCompraDao()

    suspend fun guardarCompra(
        usuarioId: Int,
        items: List<CarritoItem>,
        total: Double
    ): HistorialCompra? {
        return try {
            val compraEntity = HistorialCompraEntity(
                usuarioId = usuarioId,
                total = total,
                fecha = System.currentTimeMillis(),
                estado = "Completada"
            )

            val compraId = dao.insertarCompra(compraEntity).toInt()

            val itemsEntity = items.map { item ->
                HistorialCompraItemEntity(
                    historialCompraId = compraId,
                    productoId = item.producto.id ?: 0,
                    nombreProducto = item.producto.nombre,
                    cantidad = item.cantidad,
                    precioUnitario = item.precioUnitario,
                    subtotal = item.subtotal
                )
            }

            dao.insertarItems(itemsEntity)

            HistorialCompra(
                id = compraId,
                usuarioId = usuarioId,
                items = items,
                total = total,
                fecha = Date(System.currentTimeMillis()),
                estado = "Completada"
            )
        } catch (e: Exception) {
            println("Error al guardar compra: ${e.message}")
            throw e
        }
    }

    suspend fun obtenerHistorialPorUsuario(usuarioId: Int): List<HistorialCompra> {
        return try {
            val compras = dao.obtenerComprasPorUsuario(usuarioId)
            compras.map { compra ->
                val items = dao.obtenerItemsDeCompra(compra.id)
                val carritoItems = items.map { item ->
                    CarritoItem(
                        id = item.id,
                        producto = com.example.myapplication.data.model.Producto(
                            id = item.productoId,
                            nombre = item.nombreProducto,
                            precio = item.precioUnitario,
                            descripcion = "",
                            categoria = "",
                            stock = 0
                        ),
                        cantidad = item.cantidad,
                        precioUnitario = item.precioUnitario
                    )
                }

                HistorialCompra(
                    id = compra.id,
                    usuarioId = compra.usuarioId,
                    items = carritoItems,
                    total = compra.total,
                    fecha = Date(compra.fecha),
                    estado = compra.estado
                )
            }
        } catch (e: Exception) {
            println("Error al obtener historial: ${e.message}")
            emptyList()
        }
    }

    suspend fun obtenerCompraPorId(compraId: Int): HistorialCompra? {
        return try {
            val compra = dao.obtenerCompraPorId(compraId) ?: return null
            val items = dao.obtenerItemsDeCompra(compraId)
            val carritoItems = items.map { item ->
                CarritoItem(
                    id = item.id,
                    producto = com.example.myapplication.data.model.Producto(
                        id = item.productoId,
                        nombre = item.nombreProducto,
                        precio = item.precioUnitario,
                        descripcion = "",
                        categoria = "",
                        stock = 0
                    ),
                    cantidad = item.cantidad,
                    precioUnitario = item.precioUnitario
                )
            }

            HistorialCompra(
                id = compra.id,
                usuarioId = compra.usuarioId,
                items = carritoItems,
                total = compra.total,
                fecha = Date(compra.fecha),
                estado = compra.estado
            )
        } catch (e: Exception) {
            println("Error al obtener compra: ${e.message}")
            null
        }
    }
}
