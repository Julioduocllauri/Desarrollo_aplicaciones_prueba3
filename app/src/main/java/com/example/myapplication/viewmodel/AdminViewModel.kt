package com.example.myapplication.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.myapplication.data.model.Producto
import com.example.myapplication.data.remote.ProductoDTO
import com.example.myapplication.repository.ProductoRepositoryImpl
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

class AdminViewModel : ViewModel() {
    private val repository = ProductoRepositoryImpl()
    
    private val _productos = MutableStateFlow<List<Producto>>(emptyList())
    val productos: StateFlow<List<Producto>> = _productos
    
    private val _isLoading = MutableStateFlow(false)
    val isLoading: StateFlow<Boolean> = _isLoading
    
    private val _error = MutableStateFlow<String?>(null)
    val error: StateFlow<String?> = _error
    
    init {
        obtenerProductos()
    }
    
    fun obtenerProductos() {
        viewModelScope.launch {
            _isLoading.value = true
            try {
                val productos = repository.obtenerProductos()
                _productos.value = productos
                _error.value = null
            } catch (e: Exception) {
                _error.value = e.message
            } finally {
                _isLoading.value = false
            }
        }
    }
    
    fun actualizarStock(id: Int, nuevoStock: Int) {
        viewModelScope.launch {
            _isLoading.value = true
            try {
                val producto = _productos.value.find { it.id == id }
                if (producto != null) {
                    val dto = ProductoDTO(
                        nombre = producto.nombre,
                        descripcion = producto.descripcion,
                        url = producto.url,
                        precio = producto.precio,
                        stock = nuevoStock
                    )
                    repository.actualizarProducto(id, dto)
                    obtenerProductos()
                    _error.value = null
                }
            } catch (e: Exception) {
                _error.value = e.message
            } finally {
                _isLoading.value = false
            }
        }
    }
    
    fun eliminarProducto(id: Int) {
        viewModelScope.launch {
            _isLoading.value = true
            try {
                repository.eliminarProducto(id)
                obtenerProductos()
                _error.value = null
            } catch (e: Exception) {
                _error.value = e.message
            } finally {
                _isLoading.value = false
            }
        }
    }
    
    fun agregarProducto(
        nombre: String,
        descripcion: String,
        url: String,
        precio: Double,
        stock: Int
    ) {
        viewModelScope.launch {
            _isLoading.value = true
            try {
                val dto = ProductoDTO(
                    nombre = nombre,
                    descripcion = descripcion,
                    url = url,
                    precio = precio,
                    stock = stock
                )
                repository.guardarProducto(dto)
                obtenerProductos()
                _error.value = null
            } catch (e: Exception) {
                _error.value = e.message
            } finally {
                _isLoading.value = false
            }
        }
    }
}

