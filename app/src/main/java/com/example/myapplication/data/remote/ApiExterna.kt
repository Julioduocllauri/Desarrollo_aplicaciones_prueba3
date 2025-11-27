package com.example.myapplication.data.remote

import com.example.myapplication.data.model.Post
import com.example.myapplication.data.model.Comment
import retrofit2.http.GET
import retrofit2.http.Path

interface ApiExterna {

    @GET("posts")
    suspend fun getPosts(): List<Post>

    @GET("posts/{id}")
    suspend fun getPostById(@Path("id") id: Int): Post

    @GET("posts/{postId}/comments")
    suspend fun getCommentsByPostId(@Path("postId") postId: Int): List<Comment>
}
