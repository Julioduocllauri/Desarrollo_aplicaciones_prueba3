package com.example.myapplication.viewmodel

import android.content.Context
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.myapplication.data.model.HistorialCompra
import com.example.myapplication.data.model.CarritoItem
import com.example.myapplication.data.local.AppDatabase
import com.example.myapplication.data.local.CompraEntity
import com.google.gson.Gson
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import java.sql.Date

class HistorialCompraViewModel(private val context: Context? = null) : ViewModel() {

    private val _historial = MutableStateFlow<List<HistorialCompra>>(emptyList())
    private val _isLoading = MutableStateFlow(false)
    private val _error = MutableStateFlow<String?>(null)

    val historial: StateFlow<List<HistorialCompra>> = _historial
    val isLoading: StateFlow<Boolean> = _isLoading
    val error: StateFlow<String?> = _error

    private var database: AppDatabase? = null

    init {
        if (context != null) {
            database = AppDatabase.getInstance(context)
        }
        cargarHistorial()
    }

    fun cargarHistorial() {
        viewModelScope.launch {
            try {
                _isLoading.value = true
                if (database != null) {
                    val compras = database!!.compraDao().obtenerTodosLasCompras()
                    val historialConvertido = compras.map { convertirEntityAHistorial(it) }
                    _historial.value = historialConvertido
                } else {
                    _historial.value = emptyList()
                }
                _error.value = null
            } catch (e: Exception) {
                _error.value = e.localizedMessage ?: "Error al cargar historial"
            } finally {
                _isLoading.value = false
            }
        }
    }

    fun agregarCompra(usuarioId: Int, items: List<CarritoItem>, total: Double) {
        viewModelScope.launch {
            try {
                _isLoading.value = true
                if (database != null) {
                    val itemsJson = Gson().toJson(items)
                    val compraEntity = CompraEntity(
                        usuarioId = usuarioId,
                        total = total,
                        estado = "Completada",
                        fecha = System.currentTimeMillis(),
                        itemsJson = itemsJson
                    )
                    database!!.compraDao().insertarCompra(compraEntity)
                    cargarHistorial()
                }
                _error.value = null
            } catch (e: Exception) {
                _error.value = e.localizedMessage ?: "Error al agregar compra"
            } finally {
                _isLoading.value = false
            }
        }
    }

    fun agregarAlHistorial(compra: HistorialCompra) {
        agregarCompra(compra.usuarioId, compra.items, compra.total)
    }

    fun obtenerHistorialPorUsuario(usuarioId: Int): List<HistorialCompra> {
        return _historial.value.filter { it.usuarioId == usuarioId }
    }

    private fun convertirEntityAHistorial(entity: CompraEntity): HistorialCompra {
        val items = try {
            val itemsArray = Gson().fromJson(entity.itemsJson, Array<CarritoItem>::class.java)
            itemsArray?.toList() ?: emptyList()
        } catch (e: Exception) {
            emptyList()
        }
        
        return HistorialCompra(
            id = entity.id,
            usuarioId = entity.usuarioId,
            items = items,
            total = entity.total,
            estado = entity.estado,
            fecha = Date(entity.fecha)
        )
    }
}
