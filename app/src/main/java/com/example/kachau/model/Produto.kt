package com.example.kachau.model

data class Produto(
    val id: Int?,
    val title: String?,
    val price: Double?,
    val image: String?,
    val description: String?,
    val rating: Rating?
)

data class Rating(
    val rate: Double?,
    val count: Int?
)