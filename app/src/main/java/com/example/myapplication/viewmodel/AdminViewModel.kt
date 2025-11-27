package com.example.myapplication.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.myapplication.data.model.Producto
import com.example.myapplication.data.model.Usuario
import com.example.myapplication.data.remote.ProductoDTO
import com.example.myapplication.repository.ProductoRepositoryImpl
import com.example.myapplication.repository.UsuarioLocalRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

class AdminViewModel : ViewModel() {
    private val productoRepository = ProductoRepositoryImpl()
    
    private val _productos = MutableStateFlow<List<Producto>>(emptyList())
    val productos: StateFlow<List<Producto>> = _productos
    
    private val _usuarios = MutableStateFlow<List<Usuario>>(emptyList())
    val usuarios: StateFlow<List<Usuario>> = _usuarios
    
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
                val productos = productoRepository.obtenerProductos()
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
                        stock = nuevoStock,
                        activo = true,
                        destacado = false
                    )
                    productoRepository.actualizarProducto(id, dto)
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
                productoRepository.eliminarProducto(id)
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
        urlImagen: String?,
        urlMercado: String?,
        precio: Double,
        categoria: String? = null,
        stock: Int
    ) {
        viewModelScope.launch {
            _isLoading.value = true
            try {
                val dto = ProductoDTO(
                    nombre = nombre,
                    descripcion = descripcion,
                    url = urlMercado,
                    precio = precio,
                    stock = stock,
                    activo = true,
                    destacado = false,
                    urlImagen = urlImagen,
                    categoria = categoria
                )
                productoRepository.guardarProducto(dto)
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

