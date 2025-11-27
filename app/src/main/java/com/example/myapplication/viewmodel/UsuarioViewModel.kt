package com.example.myapplication.viewmodel

import android.content.Context
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.myapplication.data.model.Usuario
import com.example.myapplication.data.model.UsuarioRegistro
import com.example.myapplication.repository.UsuarioLocalRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

class UsuarioViewModel(
    private val context: Context? = null
) : ViewModel() {

    private val repository by lazy { UsuarioLocalRepository(context!!) }

    private val _usuarioActual = MutableStateFlow<Usuario?>(null)
    private val _isLoading = MutableStateFlow(false)
    private val _error = MutableStateFlow<String?>(null)
    private val _registroExitoso = MutableStateFlow(false)

    val usuarioActual: StateFlow<Usuario?> = _usuarioActual
    val isLoading: StateFlow<Boolean> = _isLoading
    val error: StateFlow<String?> = _error
    val registroExitoso: StateFlow<Boolean> = _registroExitoso

    fun login(correo: String, password: String) {
        viewModelScope.launch {
            try {
                _isLoading.value = true
                _error.value = null
                val usuario = repository.login(correo, password)
                if (usuario != null) {
                    _usuarioActual.value = usuario
                } else {
                    _error.value = "Correo o contraseña incorrectos"
                }
            } catch (e: Exception) {
                _error.value = e.localizedMessage ?: "Error al iniciar sesión"
            } finally {
                _isLoading.value = false
            }
        }
    }

    fun registrar(usuario: Usuario) {
        viewModelScope.launch {
            try {
                _isLoading.value = true
                _error.value = null
                _registroExitoso.value = false
                val nuevoUsuario = repository.registrar(usuario.nombre, usuario.correo, usuario.password)
                if (nuevoUsuario != null) {
                    _usuarioActual.value = nuevoUsuario
                    _registroExitoso.value = true
                } else {
                    _error.value = "Error al registrar el usuario"
                }
            } catch (e: Exception) {
                _error.value = e.localizedMessage ?: "Error al registrar"
                _registroExitoso.value = false
            } finally {
                _isLoading.value = false
            }
        }
    }

    fun obtenerUsuario(id: Int) {
        viewModelScope.launch {
            try {
                _isLoading.value = true
                _error.value = null
                _usuarioActual.value = repository.obtenerPorId(id)
            } catch (e: Exception) {
                _error.value = e.localizedMessage ?: "Error al obtener usuario"
            } finally {
                _isLoading.value = false
            }
        }
    }

    fun logout() {
        _usuarioActual.value = null
        _registroExitoso.value = false
        _error.value = null
    }
}
