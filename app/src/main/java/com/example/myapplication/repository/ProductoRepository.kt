package com.example.myapplication.repository

import com.example.myapplication.data.model.Producto
import com.example.myapplication.data.remote.ProductoDTO
import com.example.myapplication.data.remote.RetrofitInstance

interface ProductoRepository {
    suspend fun obtenerTodosProductos(): List<Producto>
    suspend fun obtenerProductoPorId(id: Int): Producto
    suspend fun obtenerProductos(): List<Producto>
    suspend fun guardarProducto(dto: ProductoDTO): Producto
    suspend fun actualizarProducto(id: Int, dto: ProductoDTO): Producto
    suspend fun eliminarProducto(id: Int): Unit
}

class ProductoRepositoryImpl : ProductoRepository {
    override suspend fun obtenerTodosProductos(): List<Producto> {
        return RetrofitInstance.apiBackend.getAllProductos()
    }

    override suspend fun obtenerProductoPorId(id: Int): Producto {
        return RetrofitInstance.apiBackend.getProductoById(id)
    }
    
    override suspend fun obtenerProductos(): List<Producto> {
        return RetrofitInstance.apiBackend.getAllProductos()
    }
    
    override suspend fun guardarProducto(dto: ProductoDTO): Producto {
        return RetrofitInstance.apiBackend.saveProducto(dto)
    }
    
    override suspend fun actualizarProducto(id: Int, dto: ProductoDTO): Producto {
        return RetrofitInstance.apiBackend.updateProducto(id, dto)
    }
    
    override suspend fun eliminarProducto(id: Int): Unit {
        return RetrofitInstance.apiBackend.deleteProducto(id)
    }
}
