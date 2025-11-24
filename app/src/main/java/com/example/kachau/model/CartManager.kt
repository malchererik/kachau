package com.example.kachau.model

import androidx.compose.runtime.mutableStateListOf

object CartManager {
    val items = mutableStateListOf<Produto>()

    fun add(produto: Produto) {
        items.add(produto)
    }

    fun remove(produto: Produto) {
        items.remove(produto)
    }

    fun clear() {
        items.clear()
    }

    fun getTotal(): Double {
        return items.sumOf { it.price ?: 0.0 }
    }
}