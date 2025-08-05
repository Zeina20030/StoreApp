package com.example.storetask.data

import retrofit2.Retrofit
import retrofit2.http.GET
import kotlinx.serialization.json.Json
import com.jakewharton.retrofit2.converter.kotlinx.serialization.asConverterFactory
import okhttp3.MediaType.Companion.toMediaType

interface ProductApi {
    @GET("products")
    suspend fun getProducts(): List<Product>

    companion object {
        fun create(): ProductApi {
            val json = Json { ignoreUnknownKeys = true }
            val contentType = "application/json".toMediaType()

            return Retrofit.Builder()
                .baseUrl("https://api.escuelajs.co/api/v1/")
                .addConverterFactory(json.asConverterFactory(contentType))
                .build()
                .create(ProductApi::class.java)
        }
    }
}
