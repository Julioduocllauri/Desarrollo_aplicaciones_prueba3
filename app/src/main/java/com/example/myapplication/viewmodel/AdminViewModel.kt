package com.example.myapplication.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.myapplication.data.model.Producto
import com.example.myapplication.repository.ProductoRepository
import com.example.myapplication.repository.ProductoRepositoryImpl
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

class AdminViewModel(
    private val repository: ProductoRepository = ProductoRepositoryImpl()
) : ViewModel() {

    private val _listaProductos = MutableStateFlow<List<Producto>>(emptyList())
    private val _isLoading = MutableStateFlow(false)
    private val _error = MutableStateFlow<String?>(null)
    private val _successMessage = MutableStateFlow<String?>(null)

    val listaProductos: StateFlow<List<Producto>> = _listaProductos
    val isLoading: StateFlow<Boolean> = _isLoading
    val error: StateFlow<String?> = _error
    val successMessage: StateFlow<String?> = _successMessage

    init {
        obtenerProductos()
    }

    fun obtenerProductos() {
        viewModelScope.launch {
            try {
                _isLoading.value = true
                _error.value = null
                val productos = repository.obtenerTodosProductos()
                _listaProductos.value = productos
            } catch (e: Exception) {
                _error.value = "Error al cargar productos: ${e.message}"
            } finally {
                _isLoading.value = false
            }
        }
    }

    fun actualizarStock(productoId: Int, nuevoStock: Int) {
        viewModelScope.launch {
            try {
                _isLoading.value = true
                _error.value = null
                
                val productoActual = _listaProductos.value.find { it.id == productoId }
                if (productoActual != null) {
                    // Crear producto actualizado con los mismos datos pero stock diferente
                    val productoActualizado = Producto(
                        id = productoActual.id,
                        nombre = productoActual.nombre,
                        url = productoActual.url,
                        precio = productoActual.precio,
                        descripcion = productoActual.descripcion,
                        activo = productoActual.activo,
                        destacado = productoActual.destacado,
                        stock = nuevoStock,
                        categoria = productoActual.categoria,
                        urlImagen = productoActual.urlImagen,
                        urlProducto = productoActual.urlProducto
                    )
                    
                    // Llamar al endpoint para actualizar
                    repository.actualizarProducto(productoId, productoActualizado)
                    
                    // Actualizar localmente
                    val productosActualizados = _listaProductos.value.map { producto ->
                        if (producto.id == productoId) {
                            productoActualizado
                        } else {
                            producto
                        }
                    }
                    _listaProductos.value = productosActualizados
                    _successMessage.value = "Stock actualizado correctamente"
                }
            } catch (e: Exception) {
                _error.value = "Error al actualizar stock: ${e.message}"
            } finally {
                _isLoading.value = false
            }
        }
    }

    fun eliminarProducto(productoId: Int) {
        viewModelScope.launch {
            try {
                _isLoading.value = true
                _error.value = null
                
                repository.eliminarProducto(productoId)
                
                val productosActualizados = _listaProductos.value.filter { it.id != productoId }
                _listaProductos.value = productosActualizados
                _successMessage.value = "Producto eliminado correctamente"
            } catch (e: Exception) {
                _error.value = "Error al eliminar producto: ${e.message}"
            } finally {
                _isLoading.value = false
            }
        }
    }

    fun agregarProducto(producto: Producto) {
        viewModelScope.launch {
            try {
                _isLoading.value = true
                _error.value = null
                
                repository.guardarProducto(producto)
                
                // Recargar lista
                obtenerProductos()
                _successMessage.value = "Producto agregado correctamente"
            } catch (e: Exception) {
                _error.value = "Error al agregar producto: ${e.message}"
            } finally {
                _isLoading.value = false
            }
        }
    }

    fun limpiarMensajes() {
        _error.value = null
        _successMessage.value = null
    }
}
