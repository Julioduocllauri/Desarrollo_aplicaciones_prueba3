package com.example.myapplication.data.remote

import com.google.gson.Gson
import com.google.gson.GsonBuilder
import com.google.gson.JsonDeserializer
import okhttp3.OkHttpClient
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import java.sql.Date
import java.text.SimpleDateFormat
import java.util.concurrent.TimeUnit

object RetrofitInstance {

    // Backend en Render - URL Real
    private const val BACKEND_URL = "https://queledoy-backend-7ejz.onrender.com/"
    private const val JSONPLACEHOLDER_URL = "http://jsonplaceholder.typicode.com/"

    // OkHttpClient con mejor configuración
    private val httpClient = OkHttpClient.Builder()
        .connectTimeout(30, TimeUnit.SECONDS)
        .readTimeout(30, TimeUnit.SECONDS)
        .writeTimeout(30, TimeUnit.SECONDS)
        .addInterceptor { chain ->
            val originalRequest = chain.request()
            val requestBuilder = originalRequest.newBuilder()
                .header("User-Agent", "Android-App")
                .header("Accept", "application/json")
            chain.proceed(requestBuilder.build())
        }
        .build()

    // Gson personalizado con deserializador para Date
    private val gson: Gson = GsonBuilder()
        .registerTypeAdapter(Date::class.java, JsonDeserializer { json, _, _ ->
            if (json == null) {
                null
            } else {
                try {
                    // Intenta parsear como timestamp (ms)
                    val timestamp = json.asLong
                    Date(timestamp)
                } catch (e: Exception) {
                    try {
                        // Intenta parsear como string ISO date
                        val dateString = json.asString
                        val sdf = SimpleDateFormat("yyyy-MM-dd", java.util.Locale.US)
                        Date(sdf.parse(dateString).time)
                    } catch (e2: Exception) {
                        null
                    }
                }
            }
        })
        .create()

    val apiBackend: ApiBackend by lazy {
        Retrofit.Builder()
            .baseUrl(BACKEND_URL)
            .client(httpClient)
            .addConverterFactory(GsonConverterFactory.create(gson))
            .build()
            .create(ApiBackend::class.java)
    }

    val apiExterna: ApiExterna by lazy {
        Retrofit.Builder()
            .baseUrl(JSONPLACEHOLDER_URL)
            .client(httpClient)
            .addConverterFactory(GsonConverterFactory.create())
            .build()
            .create(ApiExterna::class.java)
    }
}

