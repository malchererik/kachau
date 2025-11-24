package com.example.kachau.ui.screens

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.kachau.data.RetrofitClient
import com.example.kachau.model.Produto
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class HomeViewModel : ViewModel() {

    private val _uiState = MutableStateFlow<HomeUiState>(HomeUiState.Loading)
    val uiState: StateFlow<HomeUiState> = _uiState.asStateFlow()

    init {
        buscarProdutos()
    }

    fun buscarProdutos() {
        viewModelScope.launch {
            _uiState.value = HomeUiState.Loading
            try {
                // CORREÇÃO: Chama a função que busca só eletrônicos
                val produtos = RetrofitClient.api.buscarEletronicos()

                // LÓGICA NOVA: Como a categoria eletrônicos só tem 6 itens na API:
                // Colocamos os 3 primeiros no Carrossel
                // E o restante na Lista Vertical
                _uiState.value = HomeUiState.Success(
                    listaCarrossel = produtos.take(3),
                    listaVertical = produtos.drop(3)
                )
            } catch (e: Exception) {
                _uiState.value = HomeUiState.Error("Erro: ${e.message}")
            }
        }
    }
}

sealed class HomeUiState {
    object Loading : HomeUiState()
    data class Success(val listaCarrossel: List<Produto>, val listaVertical: List<Produto>) : HomeUiState()
    data class Error(val mensagem: String) : HomeUiState()
}