package com.example.terceiraapp.ui.home.details

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Checkbox
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.navigation.NavController
import com.example.terceiraapp.Screen

/**
 * Ecrã de detalhes do carrinho que lista os respetivos produtos e permite marcar como concluídos.
 */
@Composable
fun KartDetailView(
    navController: NavController,
    kartId: String,
    modifier: Modifier = Modifier
) {
    val viewModel: KartDetailViewModel = hiltViewModel()
    val uiState by viewModel.uiState.collectAsState()

    LaunchedEffect(kartId) { viewModel.load(kartId) }

    Box(modifier = modifier.fillMaxSize()) {
        LazyColumn(modifier = Modifier.fillMaxSize()) {
            items(uiState.products) { product ->
                val qty = product.quantity ?: 0.0
                val qtyText = if (qty % 1.0 == 0.0) qty.toInt().toString() else qty.toString()

                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 16.dp, vertical = 4.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Checkbox(
                        checked = product.checked ?: false,
                        onCheckedChange = { viewModel.toggle(kartId, product) }
                    )
                    Text("${product.name}  x$qtyText")
                }
            }
        }

        uiState.error?.let {
            Text(it, modifier = Modifier.align(Alignment.TopCenter).padding(16.dp))
        }

        // Botão flutuante para adicionar um novo produto ao carrinho
        FloatingActionButton(
            onClick = { navController.navigate(Screen.AddProduct.createRoute(kartId)) },
            modifier = Modifier.align(Alignment.BottomEnd).padding(16.dp)
        ) { Text("+") }
    }
}
