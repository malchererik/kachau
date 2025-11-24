package com.example.kachau.data

import com.example.kachau.model.Produto
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import retrofit2.http.GET
import retrofit2.http.Path

interface FakeStoreService {
    // Busca apenas produtos da categoria eletrônicos
    @GET("products/category/electronics")
    suspend fun buscarEletronicos(): List<Produto>

    // Busca detalhes de um produto específico pelo ID
    @GET("products/{id}")
    suspend fun buscarProdutoUnico(@Path("id") id: Int): Produto
}

// Singleton para conexão com a API
object RetrofitClient {
    private const val BASE_URL = "https://fakestoreapi.com/"

    val api: FakeStoreService by lazy {
        Retrofit.Builder()
            .baseUrl(BASE_URL)
            .addConverterFactory(GsonConverterFactory.create())
            .build()
            .create(FakeStoreService::class.java)
    }
}