package com.example.myapplication.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.myapplication.data.model.Producto
import com.example.myapplication.repository.ProductoRepository
import com.example.myapplication.repository.ProductoRepositoryImpl
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import kotlinx.coroutines.delay

class ProductoViewModel(
    private val repository: ProductoRepository = ProductoRepositoryImpl()
) : ViewModel() {

    private val _listaProductos = MutableStateFlow<List<Producto>>(emptyList())
    private val _productoDetalle = MutableStateFlow<Producto?>(null)
    private val _isLoading = MutableStateFlow(false)
    private val _error = MutableStateFlow<String?>(null)
    private val _refreshCounter = MutableStateFlow(0)

    val listaProductos: StateFlow<List<Producto>> = _listaProductos
    val productoDetalle: StateFlow<Producto?> = _productoDetalle
    val isLoading: StateFlow<Boolean> = _isLoading
    val error: StateFlow<String?> = _error
    val refreshCounter: StateFlow<Int> = _refreshCounter

    init {
        obtenerProductos()
        // Refresca automáticamente cada 5 segundos
        startAutoRefresh()
    }

    private fun startAutoRefresh() {
        viewModelScope.launch {
            while (true) {
                delay(5000) // 5 segundos
                obtenerProductos()
            }
        }
    }

    fun obtenerProductos() {
        viewModelScope.launch {
            try {
                _isLoading.value = true
                _error.value = null
                val productos = repository.obtenerTodosProductos()
                _listaProductos.value = productos
                _refreshCounter.value++ // Incrementa el contador para forzar recomposición
            } catch (e: Exception) {
                _error.value = "Error: ${e.message ?: "Error desconocido"}"
                println("ERROR PRODUCTOS: ${e.localizedMessage}")
                e.printStackTrace()
            } finally {
                _isLoading.value = false
            }
        }
    }

    fun obtenerProductoPorId(id: Int) {
        viewModelScope.launch {
            try {
                _isLoading.value = true
                _error.value = null
                _productoDetalle.value = repository.obtenerProductoPorId(id)
            } catch (e: Exception) {
                _error.value = e.localizedMessage ?: "Error al obtener producto"
            } finally {
                _isLoading.value = false
            }
        }
    }

    fun refrescarProductos() {
        obtenerProductos()
    }
}
