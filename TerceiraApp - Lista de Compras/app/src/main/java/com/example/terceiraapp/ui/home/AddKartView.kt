package com.example.terceiraapp.ui.home

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.navigation.NavController

/**
 * Ecrã para adicionar um novo carrinho de compras.
 */
@Composable
fun AddKartView(
    navController: NavController,
    modifier: Modifier = Modifier
) {
    val viewModel: AddKartViewModel = hiltViewModel()
    val uiState by viewModel.uiState.collectAsState()

    Column(
        modifier = modifier.fillMaxSize(),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        TextField(
            value = uiState.name,
            label = { Text("Nome do carrinho") },
            onValueChange = { viewModel.updateName(it) },
            modifier = Modifier.padding(8.dp)
        )
        Button(
            onClick = { viewModel.save { navController.popBackStack() } },
            enabled = !uiState.isLoading,
            modifier = Modifier.padding(8.dp)
        ) { Text("Guardar") }

        uiState.error?.let { Text(it, modifier = Modifier.padding(8.dp)) }
    }
}
