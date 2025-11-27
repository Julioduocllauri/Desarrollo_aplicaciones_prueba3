package com.example.myapplication.viewmodel

import android.content.Context
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.myapplication.data.model.HistorialCompra
import com.example.myapplication.repository.HistorialCompraRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

class HistorialCompraViewModel(
    private val context: Context? = null
) : ViewModel() {

    private val repository by lazy { HistorialCompraRepository(context!!) }

    private val _historial = MutableStateFlow<List<HistorialCompra>>(emptyList())
    private val _isLoading = MutableStateFlow(false)
    private val _error = MutableStateFlow<String?>(null)
    private val _compraActual = MutableStateFlow<HistorialCompra?>(null)

    val historial: StateFlow<List<HistorialCompra>> = _historial
    val isLoading: StateFlow<Boolean> = _isLoading
    val error: StateFlow<String?> = _error
    val compraActual: StateFlow<HistorialCompra?> = _compraActual

    fun cargarHistorialPorUsuario(usuarioId: Int) {
        viewModelScope.launch {
            try {
                _isLoading.value = true
                _error.value = null
                val compras = repository.obtenerHistorialPorUsuario(usuarioId)
                _historial.value = compras
            } catch (e: Exception) {
                _error.value = e.localizedMessage ?: "Error al cargar historial"
            } finally {
                _isLoading.value = false
            }
        }
    }

    fun obtenerDetalleCompra(compraId: Int) {
        viewModelScope.launch {
            try {
                _isLoading.value = true
                _error.value = null
                val compra = repository.obtenerCompraPorId(compraId)
                _compraActual.value = compra
            } catch (e: Exception) {
                _error.value = e.localizedMessage ?: "Error al obtener detalle"
            } finally {
                _isLoading.value = false
            }
        }
    }

    fun limpiar() {
        _historial.value = emptyList()
        _compraActual.value = null
        _error.value = null
    }
}
