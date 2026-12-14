package com.example.terceiraapp

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.unit.dp
import com.example.terceiraapp.AuthRepository

@Composable
fun LoginScreen(onLoggedIn: ()-> Unit){
    val repo = remember { AuthRepository() }
    val email by remember { mutableStateOf("") }
    val password by remember {mutableStateOf("")}
    val error by remember { mutableStateOf<String?>(null) }

    Column(
        modifier = Modifier.fillMaxSize().padding(24.dp),
        verticalArrangement = Arrangement.Center
    ){
        OutlineFieldText
    }
}

