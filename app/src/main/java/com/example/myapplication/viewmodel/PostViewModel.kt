package com.example.myapplication.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.myapplication.data.model.Post
import com.example.myapplication.data.model.Comment
import com.example.myapplication.repository.PostRepository
import com.example.myapplication.repository.PostRepositoryImpl
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

class PostViewModel(
    private val repository: PostRepository = PostRepositoryImpl()
) : ViewModel() {

    private val _listaPosts = MutableStateFlow<List<Post>>(emptyList())
    private val _comentarios = MutableStateFlow<List<Comment>>(emptyList())
    private val _isLoading = MutableStateFlow(false)
    private val _error = MutableStateFlow<String?>(null)

    val listaPosts: StateFlow<List<Post>> = _listaPosts
    val comentarios: StateFlow<List<Comment>> = _comentarios
    val isLoading: StateFlow<Boolean> = _isLoading
    val error: StateFlow<String?> = _error

    init {
        obtenerPosts()
    }

    fun obtenerPosts() {
        viewModelScope.launch {
            try {
                _isLoading.value = true
                _error.value = null
                _listaPosts.value = repository.obtenerTodosPosts()
            } catch (e: Exception) {
                _error.value = e.localizedMessage ?: "Error al obtener posts"
            } finally {
                _isLoading.value = false
            }
        }
    }

    fun obtenerComentarios(postId: Int) {
        viewModelScope.launch {
            try {
                _isLoading.value = true
                _error.value = null
                _comentarios.value = repository.obtenerComentariosPorPostId(postId)
            } catch (e: Exception) {
                _error.value = e.localizedMessage ?: "Error al obtener comentarios"
            } finally {
                _isLoading.value = false
            }
        }
    }
}