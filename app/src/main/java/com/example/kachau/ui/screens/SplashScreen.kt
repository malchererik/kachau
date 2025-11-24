package com.example.kachau.ui.screens // 1. O pacote correto

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.size
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import kotlinx.coroutines.delay
// 2. Importante: Importar o R do seu projeto para ele achar as imagens
import com.example.kachau.R
import com.example.kachau.model.SessionManager
// 3. Importante: Importar as cores do seu tema (se der erro, veja a nota abaixo)
import com.example.kachau.ui.theme.BrandCyan

@Composable
fun SplashScreen(onNavigateToHome: () -> Unit) {
    LaunchedEffect(Unit) {
        delay(3000)
        // Verifica se o usuário já existe na sessão
        if (SessionManager.usuarioLogado != null) {
            onNavigateToHome() // Vai direto pra Home
        } else {
            // Se o login não estiver feito, você pode mandar pro Login
            // Mas no seu código atual, a Splash manda pra Home e a Home tem botão de login.
            // Se quiser forçar login: navController.navigate("login")
            // Vou manter como estava (Home), mas saiba que agora ele lembra!
            onNavigateToHome()
        }
    }

    // 4. Apaguei a definição de cor que estava aqui (val BrandCyan = ...).
    // Agora ele vai usar a que está importada lá em cima.

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(color = BrandCyan),
        contentAlignment = Alignment.Center
    ) {
        Image(
            // Agora o 'R' vai funcionar porque importamos lá em cima
            painter = painterResource(id = R.drawable.logo_kachau),
            contentDescription = "Logo Kachau",
            modifier = Modifier.size(250.dp)
        )
    }
}