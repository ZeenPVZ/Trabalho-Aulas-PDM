package com.example.terceiraapp.ui.home.details

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.navigation.NavController

/**
 * Ecrã para adicionar um novo produto a um carrinho específico.
 */
@Composable
fun AddProductView(
    navController: NavController,
    kartId: String,
    modifier: Modifier = Modifier
) {
    val viewModel: AddProductViewModel = hiltViewModel()
    val uiState by viewModel.uiState.collectAsState()

    Column(
        modifier = modifier.fillMaxSize(),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        // Campo de texto para o nome do produto
        TextField(
            value = uiState.name,
            label = { Text("Produto") },
            onValueChange = { viewModel.updateName(it) },
            modifier = Modifier.padding(8.dp)
        )
        // Campo de texto para a quantidade
        TextField(
            value = uiState.quantity,
            label = { Text("Quantidade") },
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
            onValueChange = { viewModel.updateQuantity(it) },
            modifier = Modifier.padding(8.dp)
        )
        Button(
            onClick = { viewModel.save(kartId) { navController.popBackStack() } },
            enabled = !uiState.isLoading,
            modifier = Modifier.padding(8.dp)
        ) { Text("Guardar") }

        uiState.error?.let { Text(it, modifier = Modifier.padding(8.dp)) }
    }
}
