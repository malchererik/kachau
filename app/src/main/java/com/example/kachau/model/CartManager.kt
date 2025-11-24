package com.example.kachau.model

import androidx.compose.runtime.mutableStateListOf

object CartManager {
    // Lista que avisa a tela quando muda
    val items = mutableStateListOf<Produto>()

    fun add(produto: Produto) {
        // Adiciona na lista
        items.add(produto)
    }

    fun remove(produto: Produto) {
        // Remove da lista
        items.remove(produto)
    }

    fun clear() {
        items.clear()
    }

    fun getTotal(): Double {
        // Soma todos os preços (se o preço for nulo, soma 0)
        return items.sumOf { it.price ?: 0.0 }
    }
}