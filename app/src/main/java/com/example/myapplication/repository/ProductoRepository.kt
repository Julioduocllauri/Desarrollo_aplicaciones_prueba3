package com.example.myapplication.repository

import com.example.myapplication.data.model.Producto
import com.example.myapplication.data.remote.RetrofitInstance

interface ProductoRepository {
    suspend fun obtenerTodosProductos(): List<Producto>
    suspend fun obtenerProductoPorId(id: Int): Producto
}

class ProductoRepositoryImpl : ProductoRepository {
    override suspend fun obtenerTodosProductos(): List<Producto> {
        return RetrofitInstance.apiBackend.getAllProductos()
    }

    override suspend fun obtenerProductoPorId(id: Int): Producto {
        return RetrofitInstance.apiBackend.getProductoById(id)
    }
}
