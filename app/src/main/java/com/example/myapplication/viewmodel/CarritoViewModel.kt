package com.example.myapplication.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.myapplication.data.model.CarritoItem
import com.example.myapplication.repository.CarritoRepository
import com.example.myapplication.repository.CarritoRepositoryImpl
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

class CarritoViewModel(
    private val repository: CarritoRepository = CarritoRepositoryImpl()
) : ViewModel() {

    private val _items = MutableStateFlow<List<CarritoItem>>(emptyList())
    private val _total = MutableStateFlow(0.0)
    private val _isLoading = MutableStateFlow(false)
    private val _error = MutableStateFlow<String?>(null)

    val items: StateFlow<List<CarritoItem>> = _items
    val listaCarrito: StateFlow<List<CarritoItem>> = _items
    val total: StateFlow<Double> = _total
    val isLoading: StateFlow<Boolean> = _isLoading
    val error: StateFlow<String?> = _error

    init {
        cargarItems()
    }

    fun cargarItems() {
        viewModelScope.launch {
            try {
                _isLoading.value = true
                _items.value = repository.obtenerItems()
                _total.value = repository.calcularTotal()
            } catch (e: Exception) {
                _error.value = e.localizedMessage ?: "Error al cargar carrito"
            } finally {
                _isLoading.value = false
            }
        }
    }

    fun agregarProducto(producto: com.example.myapplication.data.model.Producto) {
        viewModelScope.launch {
            try {
                val item = CarritoItem(
                    id = null,
                    producto = producto,
                    cantidad = 1,
                    precioUnitario = producto.precio
                )
                repository.agregarItem(item)
                _items.value = repository.obtenerItems()
                _total.value = repository.calcularTotal()
            } catch (e: Exception) {
                _error.value = e.localizedMessage ?: "Error al agregar producto"
            }
        }
    }

    fun agregarAlCarrito(item: CarritoItem) {
        viewModelScope.launch {
            try {
                repository.agregarItem(item)
                _items.value = repository.obtenerItems()
                _total.value = repository.calcularTotal()
            } catch (e: Exception) {
                _error.value = e.localizedMessage ?: "Error al agregar item"
            }
        }
    }

    fun eliminarDelCarrito(itemId: Int) {
        viewModelScope.launch {
            try {
                repository.eliminarItem(itemId)
                _items.value = repository.obtenerItems()
                _total.value = repository.calcularTotal()
            } catch (e: Exception) {
                _error.value = e.localizedMessage ?: "Error al eliminar item"
            }
        }
    }

    fun eliminarPorProductoId(productoId: Int) {
        viewModelScope.launch {
            try {
                repository.eliminarItemPorProductoId(productoId)
                _items.value = repository.obtenerItems()
                _total.value = repository.calcularTotal()
            } catch (e: Exception) {
                _error.value = e.localizedMessage ?: "Error al eliminar producto"
            }
        }
    }

    fun actualizarItem(item: CarritoItem) {
        viewModelScope.launch {
            try {
                repository.actualizarItem(item)
                _items.value = repository.obtenerItems()
                _total.value = repository.calcularTotal()
            } catch (e: Exception) {
                _error.value = e.localizedMessage ?: "Error al actualizar item"
            }
        }
    }

    fun limpiar() {
        viewModelScope.launch {
            try {
                repository.limpiarCarrito()
                _items.value = emptyList()
                _total.value = 0.0
            } catch (e: Exception) {
                _error.value = e.localizedMessage ?: "Error al limpiar carrito"
            }
        }
    }
}
