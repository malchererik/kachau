package com.example.kachau.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.kachau.model.SessionManager
import com.example.kachau.ui.theme.BrandCyan
import com.example.kachau.ui.theme.BrandOrange

@Composable
fun ProfileScreen(
    onNavigateToHome: () -> Unit,
    onNavigateToLogin: () -> Unit,
    onNavigateToChangePassword: () -> Unit,
    onNavigateToCart: () -> Unit // Usaremos esse para o botão "Meus Pedidos" também
) {
    val usuario = SessionManager.usuarioLogado
    val context = LocalContext.current

    Scaffold(
        bottomBar = {
            NavigationBar(containerColor = BrandOrange) {
                NavigationBarItem(
                    icon = { Icon(Icons.Default.Home, contentDescription = null, tint = Color.White) },
                    selected = false,
                    onClick = onNavigateToHome
                )
                NavigationBarItem(
                    icon = { Icon(Icons.Default.ShoppingCart, contentDescription = null, tint = Color.White) },
                    selected = false,
                    onClick = onNavigateToCart
                )
                NavigationBarItem(
                    icon = { Icon(Icons.Default.Person, contentDescription = null, tint = Color.White) },
                    selected = true,
                    onClick = { }
                )
            }
        }
    ) { paddingValues ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
                .background(BrandCyan)
                .verticalScroll(rememberScrollState())
        ) {
            Box(
                modifier = Modifier.fillMaxWidth().background(BrandOrange).padding(16.dp),
                contentAlignment = Alignment.CenterStart
            ) {
                Text("Perfil", color = Color.White, fontWeight = FontWeight.Bold, fontSize = 20.sp)
            }

            Spacer(modifier = Modifier.height(24.dp))

            if (usuario == null) {
                Column(
                    modifier = Modifier.fillMaxWidth().padding(32.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Icon(Icons.Default.AccountCircle, contentDescription = null, modifier = Modifier.size(100.dp), tint = Color.White.copy(alpha = 0.7f))
                    Spacer(modifier = Modifier.height(16.dp))
                    Text("Você não está conectado.", color = Color.White, fontSize = 18.sp, fontWeight = FontWeight.Bold)
                    Text("Faça login para ver seus pedidos e dados.", color = Color.White, fontSize = 14.sp)
                    Spacer(modifier = Modifier.height(32.dp))
                    Button(
                        onClick = onNavigateToLogin,
                        colors = ButtonDefaults.buttonColors(containerColor = BrandOrange),
                        modifier = Modifier.fillMaxWidth().height(50.dp),
                        shape = RoundedCornerShape(8.dp)
                    ) {
                        Text("Entrar ou Cadastrar", color = Color.White, fontSize = 16.sp)
                    }
                }
            } else {
                Row(
                    modifier = Modifier.padding(horizontal = 24.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Box(modifier = Modifier.size(80.dp).clip(CircleShape).background(Color.White), contentAlignment = Alignment.Center) {
                        Icon(Icons.Default.Person, contentDescription = null, modifier = Modifier.size(60.dp), tint = BrandCyan)
                    }
                    Spacer(modifier = Modifier.width(16.dp))
                    Column {
                        Text(text = "Olá, ${usuario.nome}", color = Color.White, fontWeight = FontWeight.Bold, fontSize = 20.sp)
                        Text(text = usuario.email, color = Color.White, fontSize = 14.sp)
                    }
                }

                Spacer(modifier = Modifier.height(32.dp))

                MenuOptionItem(
                    text = "Meus Dados",
                    icon = Icons.Default.Person,
                    onClick = onNavigateToChangePassword
                )

                // --- MUDANÇA AQUI: "Meus Pedidos" vai para o Carrinho ---
                MenuOptionItem(
                    text = "Meus Pedidos (Carrinho)",
                    icon = Icons.Default.ShoppingCart,
                    onClick = onNavigateToCart // <--- Redireciona pro Carrinho
                )

                MenuOptionItem(
                    text = "Sair da Conta",
                    icon = Icons.Default.ExitToApp,
                    onClick = {
                        SessionManager.logout(context)
                        onNavigateToHome()
                    }
                )

                Spacer(modifier = Modifier.height(32.dp))

                Column(modifier = Modifier.padding(horizontal = 24.dp)) {
                    Box(modifier = Modifier.background(Color.White, RoundedCornerShape(16.dp)).padding(horizontal = 16.dp, vertical = 4.dp)) {
                        Text("Sobre a Empresa", fontWeight = FontWeight.Bold, color = Color.Black)
                    }
                    Spacer(modifier = Modifier.height(16.dp))
                    Text(
                        text = "Somos uma empresa focada em conectar pessoas ao que há de melhor no universo da tecnologia. " +
                                "Nascemos com a missão de simplificar a forma como você compra e vende produtos tech — " +
                                "desde os mais avançados componentes de hardware para os que fazem parte do dia a dia de quem vive imerso em tecnologia.\n\n" +
                                "Nossa plataforma foi pensada para atender tanto profissionais da área, como entusiastas.\n\n" +
                                "Acreditamos em uma experiência de compra descomplicada e segura.",
                        color = Color.White,
                        fontSize = 14.sp,
                        textAlign = TextAlign.Justify,
                        lineHeight = 20.sp
                    )
                }
            }
        }
    }
}

@Composable
fun MenuOptionItem(text: String, icon: androidx.compose.ui.graphics.vector.ImageVector, onClick: () -> Unit) {
    Row(
        modifier = Modifier.fillMaxWidth().padding(vertical = 4.dp).height(55.dp).background(BrandOrange).clickable { onClick() }.padding(horizontal = 24.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Icon(icon, contentDescription = null, tint = Color.White)
        Spacer(modifier = Modifier.width(16.dp))
        Text(text, color = Color.White, fontWeight = FontWeight.Bold, fontSize = 18.sp)
        Spacer(modifier = Modifier.weight(1f))
        Icon(Icons.Default.KeyboardArrowRight, contentDescription = null, tint = Color.White)
    }
}