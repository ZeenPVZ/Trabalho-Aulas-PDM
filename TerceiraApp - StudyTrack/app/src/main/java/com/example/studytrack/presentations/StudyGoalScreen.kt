package com.example.studytrack.presentation

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.studytrack.data.ResultWrapper
import com.example.studytrack.domain.StudyProgress
import com.example.studytrack.model.StudyGoal

@Composable
// Apresenta o progresso e o formulário de edição da meta semanal.
fun StudyGoalScreen(
    goalState: ResultWrapper<StudyGoal?>,
    saveState: ResultWrapper<Unit>?,
    onSave: (Int) -> Unit,
    progressState: ResultWrapper<StudyProgress?>,
    onRetry: () -> Unit
) {
    // Guarda o texto introduzido na meta durante a utilização do ecrã.
    var target by rememberSaveable { mutableStateOf("") }

// Indica se o utilizador começou a editar o campo
    // Regista se o utilizador começou a editar o campo para evitar substituir a sua escrita.
    var edited by rememberSaveable { mutableStateOf(false) }

    val targetMinutes = target.toIntOrNull()

    LaunchedEffect(goalState) {
        if (goalState is ResultWrapper.Success && !edited) {
            target = goalState.data?.targetMinutes
                ?.takeIf { it > 0 }
                ?.toString()
                .orEmpty()
        }
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        Text(
            text = "Objetivo semanal",
            style = MaterialTheme.typography.headlineMedium
        )

        when (progressState) {
            ResultWrapper.Loading -> Text("A calcular progresso...")
            is ResultWrapper.Error -> {
                Column(
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Text(
                        text = progressState.message,
                        color = MaterialTheme.colorScheme.error
                    )

                    Button(onClick = onRetry) {
                        Text("Tentar novamente")
                    }
                }
            }
            is ResultWrapper.Success -> {
                val progress = progressState.data
                if (progress != null) {
                    StudyProgressCard(progress = progress)
                } else {
                    Text("Define uma meta para acompanhar o progresso.")
                }
            }
        }

        OutlinedTextField(
            value = target,
            onValueChange = { value ->
                target = value.filter(Char::isDigit)
                edited = true
            },
            label = { Text("Meta semanal em minutos") },
            modifier = Modifier.fillMaxWidth(),
            singleLine = true
        )

        Button(
            onClick = {
                targetMinutes?.let(onSave)
            },
            enabled = targetMinutes != null &&
                targetMinutes > 0 &&
                saveState != ResultWrapper.Loading,
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Guardar objetivo")
        }

        when (saveState) {
            ResultWrapper.Loading -> Text("A guardar...")
            is ResultWrapper.Success -> Text("Objetivo guardado!")
            is ResultWrapper.Error -> Text(
                text = saveState.message,
                color = MaterialTheme.colorScheme.error
            )
            null -> Unit
        }
    }
}
