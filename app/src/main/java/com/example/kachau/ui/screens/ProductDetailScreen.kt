package com.example.kachau.ui.screens

import android.widget.Toast
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.ShoppingCart
import androidx.compose.material.icons.filled.Star
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil.compose.AsyncImage
import com.example.kachau.data.RetrofitClient
import com.example.kachau.model.CartManager
import com.example.kachau.model.Produto
import com.example.kachau.ui.theme.BrandCyan
import com.example.kachau.ui.theme.BrandOrange

@Composable
fun ProductDetailScreen(productId: Int, onBack: () -> Unit) {
    var produto by remember { mutableStateOf<Produto?>(null) }
    var carregando by remember { mutableStateOf(true) }
    val context = LocalContext.current

    LaunchedEffect(productId) {
        try {
            // Carrega o produto da API
            val resultado = RetrofitClient.api.buscarProdutoUnico(productId)
            produto = resultado
            carregando = false
        } catch (e: Exception) {
            carregando = false
        }
    }

    Scaffold(
        // 1. BARRA SUPERIOR (Topo)
        topBar = {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(60.dp)
                    .background(BrandOrange),
                contentAlignment = Alignment.CenterStart
            ) {
                IconButton(onClick = onBack) {
                    Icon(Icons.Default.ArrowBack, contentDescription = "Voltar", tint = Color.White)
                }
                Text(
                    text = "Detalhes do Produto",
                    color = Color.White,
                    fontWeight = FontWeight.Bold,
                    fontSize = 18.sp,
                    modifier = Modifier.padding(start = 48.dp)
                )
            }
        },

        // 2. HUD INFERIOR (Preço e Botão Fixos)
        bottomBar = {
            if (produto != null) {
                val p = produto!!
                val preco = p.price ?: 0.0

                // Surface cria um fundo branco com sombra (elevation)
                Surface(
                    color = Color.White,
                    shadowElevation = 16.dp, // Sombra para destacar do fundo
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Row(
                        modifier = Modifier
                            .padding(16.dp) // Espaçamento interno
                            .fillMaxWidth(),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        // Lado Esquerdo: Preços
                        Column {
                            Text(
                                text = "US$ ${"%.2f".format(preco * 1.2)}",
                                style = MaterialTheme.typography.bodySmall.copy(textDecoration = TextDecoration.LineThrough),
                                color = Color.Gray
                            )
                            Text(
                                text = "US$ ${"%.2f".format(preco)}",
                                fontSize = 24.sp,
                                fontWeight = FontWeight.ExtraBold,
                                color = BrandOrange // Preço em Laranja para destacar
                            )
                            Text(
                                text = "à vista no Pix",
                                fontSize = 12.sp,
                                color = Color.Gray
                            )
                        }

                        // Lado Direito: Botão Adicionar
                        Button(
                            onClick = {
                                CartManager.add(p)
                                Toast.makeText(context, "Adicionado ao carrinho!", Toast.LENGTH_SHORT).show()
                            },
                            colors = ButtonDefaults.buttonColors(containerColor = BrandOrange),
                            shape = RoundedCornerShape(8.dp),
                            modifier = Modifier
                                .height(50.dp)
                                .width(160.dp) // Botão largo
                        ) {
                            Icon(Icons.Default.ShoppingCart, contentDescription = null, tint = Color.White)
                            Spacer(modifier = Modifier.width(8.dp))
                            Text("Adicionar", color = Color.White, fontWeight = FontWeight.Bold)
                        }
                    }
                }
            }
        }
    ) { paddingValues ->
        // 3. CONTEÚDO ROLÁVEL (Meio da tela)
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
                .background(BrandCyan)
        ) {
            if (carregando) {
                CircularProgressIndicator(color = Color.White, modifier = Modifier.align(Alignment.Center))
            } else if (produto != null) {
                val p = produto!!

                Column(
                    modifier = Modifier
                        .fillMaxSize()
                        .verticalScroll(rememberScrollState())
                        .padding(16.dp)
                ) {
                    // Título
                    Text(
                        text = p.title ?: "",
                        fontSize = 20.sp, // Aumentei um pouco
                        fontWeight = FontWeight.Bold,
                        color = Color.Black,
                        lineHeight = 24.sp
                    )

                    Spacer(modifier = Modifier.height(8.dp))

                    // Avaliação e Marca
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        val nota = p.rating?.rate ?: 0.0
                        Text("SONY", fontWeight = FontWeight.Black, fontSize = 18.sp, color = Color.DarkGray)
                        Spacer(modifier = Modifier.weight(1f))
                        Icon(Icons.Default.Star, contentDescription = null, tint = Color(0xFFFFD700)) // Estrela Dourada
                        Text(" $nota", fontWeight = FontWeight.Bold)
                    }

                    Spacer(modifier = Modifier.height(16.dp))

                    // Imagem Grande
                    Card(
                        shape = RoundedCornerShape(12.dp),
                        colors = CardDefaults.cardColors(containerColor = Color.White),
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(300.dp),
                        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
                    ) {
                        Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                            AsyncImage(
                                model = p.image,
                                contentDescription = null,
                                modifier = Modifier
                                    .fillMaxSize()
                                    .padding(24.dp), // Padding maior pra imagem respirar
                                contentScale = ContentScale.Fit
                            )
                        }
                    }

                    Spacer(modifier = Modifier.height(16.dp))

                    // Status
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Box(
                            modifier = Modifier
                                .size(10.dp)
                                .background(Color(0xFF4CAF50), CircleShape)
                        )
                        Spacer(modifier = Modifier.width(8.dp))
                        Text(
                            text = "Produto em estoque",
                            color = Color(0xFF4CAF50),
                            fontWeight = FontWeight.Bold,
                            fontSize = 16.sp
                        )
                    }

                    Spacer(modifier = Modifier.height(24.dp))

                    // Botão "Sobre o Produto" (Decorativo)
                    Button(
                        onClick = {},
                        colors = ButtonDefaults.buttonColors(containerColor = Color.White),
                        shape = RoundedCornerShape(20.dp),
                        elevation = ButtonDefaults.buttonElevation(defaultElevation = 2.dp)
                    ) {
                        Text("Especificações Técnicas", color = Color.Black)
                    }

                    Spacer(modifier = Modifier.height(16.dp))

                    // Descrição
                    Text(
                        text = "Descrição:",
                        fontWeight = FontWeight.Bold,
                        fontSize = 16.sp
                    )
                    Spacer(modifier = Modifier.height(4.dp))
                    Text(
                        text = p.description ?: "Sem descrição disponível.",
                        color = Color.DarkGray,
                        fontSize = 14.sp,
                        lineHeight = 22.sp,
                        modifier = Modifier.padding(bottom = 24.dp) // Espaço extra no fim
                    )
                }
            }
        }
    }
}