package com.example.terceiraapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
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

@AndroidEntryPoint
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            val navController = rememberNavController()
            val start = if (FirebaseAuth.getInstance().currentUser != null)
                Screen.Home.route else Screen.Login.route

            TerceiraAppTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    NavHost(
                        navController = navController,
                        startDestination = start,
                        modifier = Modifier.padding(innerPadding)
                    ) {
                        composable(Screen.Login.route) {
                            LoginView(navController = navController)
                        }
                        composable(Screen.Home.route) {
                            Column(modifier = Modifier.fillMaxSize()) {
                                TextButton(onClick = {
                                    FirebaseAuth.getInstance().signOut()
                                    navController.navigate(Screen.Login.route) {
                                        popUpTo(Screen.Home.route) { inclusive = true }
                                    }
                                }) { Text("Terminar sessão") }

                                KartView(
                                    navController = navController,
                                    modifier = Modifier.weight(1f)
                                )
                            }
                        }
                        composable(Screen.AddKart.route) {
                            AddKartView(navController = navController)
                        }
                    }
                }
            }
        }
    }
}

sealed class Screen(val route: String) {
    object Home : Screen("home")
    object Login : Screen("login")
    object AddKart : Screen("add_kart")
}
