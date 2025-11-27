package com.example.myapplication.data.remote

import com.example.myapplication.data.model.Producto
import com.example.myapplication.data.model.Usuario
import com.example.myapplication.data.model.UsuarioRegistro
import retrofit2.http.GET
import retrofit2.http.POST
import retrofit2.http.PUT
import retrofit2.http.DELETE
import retrofit2.http.Body
import retrofit2.http.Path
import retrofit2.http.Query

interface ApiBackend {

    // ===== PRODUCTOS =====
    @GET("api/v1/productos")
    suspend fun getAllProductos(): List<Producto>

    @GET("api/v1/productos/{id}")
    suspend fun getProductoById(@Path("id") id: Int): Producto
    
    @POST("api/v1/productos")
    suspend fun saveProducto(@Body dto: ProductoDTO): Producto
    
    @PUT("api/v1/productos/{id}")
    suspend fun updateProducto(@Path("id") id: Int, @Body dto: ProductoDTO): Producto
    
    @DELETE("api/v1/productos/{id}")
    suspend fun deleteProducto(@Path("id") id: Int): Unit

    // ===== USUARIOS =====
    @POST("api/v1/usuarios")
    suspend fun registrarUsuario(@Body usuarioRegistro: UsuarioRegistro): Usuario

    @GET("api/v1/usuarios/{id}")
    suspend fun getUsuarioById(@Path("id") id: Int): Usuario

    @GET("api/v1/usuarios")
    suspend fun getAllUsuarios(): List<Usuario>

    @GET("api/v1/usuarios")
    suspend fun loginUsuario(@Query("correo") correo: String, @Query("password") password: String): List<Usuario>
}
