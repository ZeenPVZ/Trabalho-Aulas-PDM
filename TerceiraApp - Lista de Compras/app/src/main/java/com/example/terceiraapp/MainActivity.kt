package com.example.terceiraapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.terceiraapp.login.LoginView
import com.example.terceiraapp.ui.home.AddKartView
import com.example.terceiraapp.ui.home.KartView
import com.example.terceiraapp.ui.theme.TerceiraAppTheme
import com.google.firebase.auth.FirebaseAuth
import dagger.hilt.android.AndroidEntryPoint
import com.example.terceiraapp.ui.home.details.AddProductView
import com.example.terceiraapp.ui.home.details.KartDetailView

/**
 * Atividade principal da aplicação, anotada com @AndroidEntryPoint para suportar Injeção de Dependências com Hilt.
 * Gere a navegação principal (NavHost) e o fluxo de autenticação/ecrãs.
 */
@AndroidEntryPoint
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            val navController = rememberNavController()
            // Determina o ecrã inicial com base no estado de autenticação do utilizador
            val start = if (FirebaseAuth.getInstance().currentUser != null)
                Screen.Home.route else Screen.Login.route

            TerceiraAppTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    NavHost(
                        navController = navController,
                        startDestination = start,
                        modifier = Modifier.padding(innerPadding)
                    ) {
                        // Ecrã de Login / Registo
                        composable(Screen.Login.route) {
                            LoginView(navController = navController)
                        }
                        // Ecrã Principal (Lista de Carrinhos)
                        composable(Screen.Home.route) {
                            Column(modifier = Modifier.fillMaxSize()) {
                                Row(
                                    modifier = Modifier.fillMaxWidth().padding(horizontal = 16.dp),
                                    horizontalArrangement = Arrangement.SpaceBetween,
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    Text(FirebaseAuth.getInstance().currentUser?.email ?: "")
                                    TextButton(onClick = {
                                        FirebaseAuth.getInstance().signOut()
                                        navController.navigate(Screen.Login.route) {
                                            popUpTo(Screen.Home.route) { inclusive = true }
                                        }
                                    }) { Text("Terminar sessão") }
                                }

                                KartView(
                                    navController = navController,
                                    modifier = Modifier.weight(1f)
                                )
                            }
                        }
                        // Ecrã de Criação de Carrinho
                        composable(Screen.AddKart.route) {
                            AddKartView(navController = navController)
                        }
                        // Ecrã de Detalhes do Carrinho (Lista de Produtos)
                        composable(Screen.KartDetail.route) { backStackEntry ->
                            val kartId = backStackEntry.arguments?.getString("kartId")!!
                            KartDetailView(navController = navController, kartId = kartId)
                        }
                        // Ecrã de Adição de Produto ao Carrinho
                        composable(Screen.AddProduct.route) { backStackEntry ->
                            val kartId = backStackEntry.arguments?.getString("kartId")!!
                            AddProductView(navController = navController, kartId = kartId)
                        }
                    }
                }
            }
        }
    }
}

/**
 * Definição das rotas de navegação da aplicação.
 */
sealed class Screen(val route: String) {
    object Home : Screen("home")
    object Login : Screen("login")
    object AddKart : Screen("add_kart")
    object KartDetail : Screen("kart_detail/{kartId}") {
        fun createRoute(kartId: String) = "kart_detail/$kartId"
    }
    object AddProduct : Screen("add_product/{kartId}") {
        fun createRoute(kartId: String) = "add_product/$kartId"
    }
}
