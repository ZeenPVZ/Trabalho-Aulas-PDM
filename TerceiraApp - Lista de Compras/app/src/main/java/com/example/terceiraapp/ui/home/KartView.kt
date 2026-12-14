package com.example.terceiraapp.ui.home

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.HorizontalDivider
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
 * Ecrã principal que lista todos os carrinhos de compras do utilizador.
 */
@Composable
fun KartView(
    navController: NavController,
    modifier: Modifier = Modifier
) {
    val viewModel: KartViewModel = hiltViewModel()
    val uiState by viewModel.uiState.collectAsState()

    // Carrega os carrinhos ao entrar no ecrã
    LaunchedEffect(Unit) { viewModel.load() }

    Box(modifier = modifier.fillMaxSize()) {
        LazyColumn(modifier = Modifier.fillMaxSize()) {
            items(uiState.karts) { kart ->
                Text(
                    text = kart.name ?: "",
                    modifier = Modifier
                        .fillMaxWidth()
                        .clickable {
                            kart.id?.let { navController.navigate(Screen.KartDetail.createRoute(it)) }
                        }
                        .padding(16.dp)
                )
                HorizontalDivider()
            }
        }

        uiState.error?.let {
            Text(it, modifier = Modifier.align(Alignment.TopCenter).padding(16.dp))
        }

        // Botão flutuante para adicionar um novo carrinho
        FloatingActionButton(
            onClick = { navController.navigate(Screen.AddKart.route) },
            modifier = Modifier.align(Alignment.BottomEnd).padding(16.dp)
        ) { Text("+") }
    }
}
