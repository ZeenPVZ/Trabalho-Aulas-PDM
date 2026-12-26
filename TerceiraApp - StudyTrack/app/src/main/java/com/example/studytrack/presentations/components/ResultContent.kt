package com.example.studytrack.presentation.components

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.studytrack.data.ResultWrapper

@Composable
// Apresenta um indicador, o conteúdo ou uma mensagem de erro conforme o estado recebido.
fun <T> ResultContent(
    state: ResultWrapper<T>,
    onRetry: () -> Unit,
    content: @Composable (T) -> Unit
) {
    when (state) {

        // Mostra o indicador enquanto os dados são carregados
        ResultWrapper.Loading -> {
            Box(
                modifier = Modifier.fillMaxSize(),
                contentAlignment = Alignment.Center
            ) {
                CircularProgressIndicator()
            }
        }

        // Apresenta os dados recebidos
        is ResultWrapper.Success -> {
            content(state.data)
        }

        // Apresenta a mensagem de erro e permite tentar novamente
        is ResultWrapper.Error -> {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(16.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Text(state.message)

                Spacer(modifier = Modifier.height(12.dp))

                Button(onClick = onRetry) {
                    Text("Tentar novamente")
                }
            }
        }
    }
}