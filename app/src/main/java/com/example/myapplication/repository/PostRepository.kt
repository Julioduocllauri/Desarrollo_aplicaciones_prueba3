package com.example.myapplication.repository

import com.example.myapplication.data.model.Post
import com.example.myapplication.data.model.Comment
import com.example.myapplication.data.remote.RetrofitInstance

interface PostRepository {
    suspend fun obtenerTodosPosts(): List<Post>
    suspend fun obtenerPostPorId(id: Int): Post
    suspend fun obtenerComentariosPorPostId(postId: Int): List<Comment>
}

class PostRepositoryImpl : PostRepository {
    override suspend fun obtenerTodosPosts(): List<Post> {
        return RetrofitInstance.apiExterna.getPosts()
    }

    override suspend fun obtenerPostPorId(id: Int): Post {
        return RetrofitInstance.apiExterna.getPostById(id)
    }

    override suspend fun obtenerComentariosPorPostId(postId: Int): List<Comment> {
        return RetrofitInstance.apiExterna.getCommentsByPostId(postId)
    }
}
