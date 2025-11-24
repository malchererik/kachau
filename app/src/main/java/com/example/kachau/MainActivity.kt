package com.example.kachau

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.runtime.Composable
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.kachau.model.SessionManager
import com.example.kachau.ui.screens.*

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        SessionManager.init(this)
        setContent {
            AppNavigation()
        }
    }
}

@Composable
fun AppNavigation() {
    val navController = rememberNavController()

    NavHost(navController = navController, startDestination = "splash") {

        composable("splash") {
            SplashScreen(onNavigateToHome = {
                navController.navigate("home") { popUpTo("splash") { inclusive = true } }
            })
        }

        composable("login") {
            LoginScreen(onLoginSuccess = { navController.popBackStack() })
        }

        composable("home") {
            HomeScreen(
                onProductClick = { produtoId -> navController.navigate("details/$produtoId") },
                onProfileClick = { navController.navigate("profile") },
                onCartClick = { navController.navigate("cart") }
            )
        }

        composable(
            route = "details/{productId}",
            arguments = listOf(navArgument("productId") { type = NavType.IntType })
        ) { backStackEntry ->
            val productId = backStackEntry.arguments?.getInt("productId") ?: 0
            ProductDetailScreen(productId = productId, onBack = { navController.popBackStack() })
        }

        composable("profile") {
            ProfileScreen(
                onNavigateToHome = { navController.navigate("home") },
                onNavigateToLogin = { navController.navigate("login") },
                onNavigateToChangePassword = { navController.navigate("change_password") },
                onNavigateToCart = { navController.navigate("cart") }
                // Removemos o onNavigateToOrders daqui
            )
        }

        composable("change_password") {
            ChangePasswordScreen(onBack = { navController.popBackStack() })
        }

        composable("cart") {
            CartScreen(
                onNavigateToHome = { navController.navigate("home") },
                onNavigateToProfile = { navController.navigate("profile") }
            )
        }
    }
}