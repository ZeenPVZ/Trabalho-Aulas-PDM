package com.example.studytrack.presentations.home

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
// Apresenta o ecrã principal e comunica a ação de abrir as disciplinas.
fun HomeScreen(
    onSubjectsClick: () -> Unit,
    onSignOutClick: () -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = "StudyTrack",
                style = MaterialTheme.typography.headlineLarge,
                modifier = Modifier.weight(1f)
            )

            TextButton(onClick = onSignOutClick) {
                Text("Terminar sessão")
            }
        }

        Text(
            text = "Organiza o teu estudo e acompanha o teu progresso.",
            style = MaterialTheme.typography.bodyLarge
        )

        Card(
            modifier = Modifier.fillMaxWidth()
        ) {
            Column(
                modifier = Modifier.padding(16.dp),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                Text(
                    text = "Disciplinas",
                    style = MaterialTheme.typography.titleLarge
                )

                Text("Consulta e adiciona as tuas disciplinas.")

                Button(onClick = onSubjectsClick) {
                    Text("Ver disciplinas")
                }
            }
        }

    }
}