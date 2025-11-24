package com.example.kachau.data

import com.example.kachau.model.Produto
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import retrofit2.http.GET
import retrofit2.http.Path

interface FakeStoreService {
    // CORREÇÃO: Voltamos para o filtro de eletrônicos
    @GET("products/category/electronics")
    suspend fun buscarEletronicos(): List<Produto>

    @GET("products/{id}")
    suspend fun buscarProdutoUnico(@Path("id") id: Int): Produto
}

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