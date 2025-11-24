package com.example.kachau.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel // Importante para o ViewModel
import coil.compose.AsyncImage
import com.example.kachau.model.Produto
import com.example.kachau.ui.theme.BrandCyan
import com.example.kachau.ui.theme.BrandOrange

// Removemos a interface e o object RetrofitClient daqui (foram para data/RetrofitService.kt)

@Composable
fun HomeScreen(
    onProductClick: (Int) -> Unit,
    onProfileClick: () -> Unit,
    onCartClick: () -> Unit,
    viewModel: HomeViewModel = viewModel() // <--- Injeta o ViewModel aqui
) {
    // A tela observa os dados do ViewModel
    val state by viewModel.uiState.collectAsState()

    Scaffold(
        bottomBar = {
            BottomNavigationBar(onProfileClick = onProfileClick, onCartClick = onCartClick)
        }
    ) { paddingValues ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
                .background(BrandCyan)
        ) {
            // TOPO
            Box(
                modifier = Modifier.fillMaxWidth().background(BrandOrange).padding(16.dp),
                contentAlignment = Alignment.CenterStart
            ) {
                Text("Kachau", color = Color.White, fontSize = 22.sp, fontWeight = FontWeight.Bold)
            }

            // GERENCIA O ESTADO (Carregando, Erro, Sucesso)
            when (val currentState = state) {
                is HomeUiState.Loading -> {
                    Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                        CircularProgressIndicator(color = Color.White)
                    }
                }
                is HomeUiState.Error -> {
                    Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                        Text("Ops! ${currentState.mensagem}", color = Color.Red, fontWeight = FontWeight.Bold)
                    }
                }
                is HomeUiState.Success -> {
                    LazyColumn(
                        contentPadding = PaddingValues(bottom = 16.dp),
                        verticalArrangement = Arrangement.spacedBy(16.dp)
                    ) {
                        // SEÇÃO 1: CARROSSEL
                        item {
                            Column {
                                Text(
                                    text = "Ofertas Relâmpago",
                                    fontSize = 20.sp,
                                    fontWeight = FontWeight.Bold,
                                    modifier = Modifier.padding(start = 16.dp, top = 16.dp, bottom = 8.dp)
                                )
                                LazyRow(
                                    contentPadding = PaddingValues(horizontal = 16.dp),
                                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                                ) {
                                    items(currentState.listaCarrossel) { produto ->
                                        CarouselItemCard(
                                            produto = produto,
                                            onClick = { onProductClick(produto.id ?: 0) }
                                        )
                                    }
                                }
                            }
                        }

                        // SEÇÃO 2: LISTA VERTICAL
                        item {
                            Text(
                                "Todos os Departamentos",
                                fontSize = 20.sp,
                                fontWeight = FontWeight.Bold,
                                modifier = Modifier.padding(horizontal = 16.dp, vertical = 8.dp)
                            )
                        }
                        items(currentState.listaVertical) { produto ->
                            Box(modifier = Modifier.padding(horizontal = 16.dp)) {
                                ProductCard(
                                    produto = produto,
                                    onClick = { onProductClick(produto.id ?: 0) }
                                )
                            }
                        }
                    }
                }
            }
        }
    }
}

// ... (Mantenha CarouselItemCard, ProductCard e BottomNavigationBar iguais estavam)
// Vou colocar só o cabeçalho deles aqui para você saber que precisa manter:

@Composable
fun CarouselItemCard(produto: Produto, onClick: () -> Unit) {
    // ... (Código do card pequeno igual antes) ...
    // Se precisar eu mando de novo, mas é o mesmo de antes
    Card(
        modifier = Modifier.width(160.dp).height(230.dp).clickable { onClick() },
        colors = CardDefaults.cardColors(containerColor = Color.White),
        shape = RoundedCornerShape(12.dp)
    ) {
        Column(modifier = Modifier.padding(12.dp), horizontalAlignment = Alignment.CenterHorizontally) {
            AsyncImage(model = produto.image, contentDescription = null, modifier = Modifier.size(100.dp).clip(RoundedCornerShape(8.dp)), contentScale = ContentScale.Fit)
            Spacer(modifier = Modifier.height(8.dp))
            Text(text = produto.title ?: "Sem nome", maxLines = 2, overflow = TextOverflow.Ellipsis, fontSize = 14.sp, fontWeight = FontWeight.Bold, color = Color.Black)
            Spacer(modifier = Modifier.weight(1f))
            Text(text = "OFERTA", color = Color.Red, fontSize = 10.sp, fontWeight = FontWeight.Bold)
            val preco = produto.price ?: 0.0
            Text(text = "US$ ${"%.2f".format(preco)}", fontSize = 16.sp, fontWeight = FontWeight.ExtraBold, color = BrandOrange)
        }
    }
}

@Composable
fun ProductCard(produto: Produto, onClick: () -> Unit) {
    // ... (Código do card grande igual antes) ...
    Card(
        modifier = Modifier.fillMaxWidth().clickable { onClick() },
        colors = CardDefaults.cardColors(containerColor = Color.White),
        shape = RoundedCornerShape(8.dp)
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            AsyncImage(model = produto.image, contentDescription = null, modifier = Modifier.fillMaxWidth().height(200.dp), contentScale = ContentScale.Fit)
            Spacer(modifier = Modifier.height(8.dp))
            Text(text = produto.title ?: "Sem nome", maxLines = 2, fontWeight = FontWeight.Bold, color = Color.Black)
            val preco = produto.price ?: 0.0
            Text(text = "US$ ${"%.2f".format(preco * 1.2)}", style = MaterialTheme.typography.bodySmall.copy(textDecoration = TextDecoration.LineThrough), color = Color.Gray)
            Text(text = "US$ ${"%.2f".format(preco)}", fontSize = 20.sp, fontWeight = FontWeight.Bold, color = Color.Black)
            Text("Frete Grátis", fontSize = 12.sp, color = Color.Green)
        }
    }
}

@Composable
fun BottomNavigationBar(onProfileClick: () -> Unit, onCartClick: () -> Unit) {
    NavigationBar(containerColor = BrandOrange) {
        NavigationBarItem(icon = { Icon(Icons.Default.Home, contentDescription = null, tint = Color.White) }, selected = true, onClick = { }, label = {})
        NavigationBarItem(icon = { Icon(Icons.Default.ShoppingCart, contentDescription = null, tint = Color.White) }, selected = false, onClick = onCartClick, label = {})
        NavigationBarItem(icon = { Icon(Icons.Default.Person, contentDescription = null, tint = Color.White) }, selected = false, onClick = onProfileClick, label = {})
    }
}