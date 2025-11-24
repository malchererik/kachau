package com.example.kachau.model

data class Produto(
    val id: Int?,
    val title: String?,
    val price: Double?,
    val image: String?,
    val description: String?, // <--- Novo: Descrição longa
    val rating: Rating?       // <--- Novo: Nota do produto
)

data class Rating(
    val rate: Double?, // A nota (ex: 4.5)
    val count: Int?    // Quantos votos
)