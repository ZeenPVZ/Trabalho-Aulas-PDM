package com.example.studytrack.presentation.sessions

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.text.KeyboardOptions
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
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import com.example.studytrack.data.ResultWrapper
import com.example.studytrack.domain.validateDuration

@Composable
// Apresenta o formulário de registo de uma sessão de estudo.
fun StudySessionScreen(
    addState: ResultWrapper<Unit>?,
    onSave: (Int, String) -> Unit
) {
    // Indica se a duração introduzida precisa de ser corrigida.
    var durationError by rememberSaveable { mutableStateOf(false) }
    var duration by rememberSaveable { mutableStateOf("") }
    var description by rememberSaveable { mutableStateOf("") }

    LaunchedEffect(addState) {
        if (addState is ResultWrapper.Success) {
            duration = ""
            description = ""
            durationError = false
        }
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        Text(
            text = "Registar sessão",
            style = MaterialTheme.typography.headlineMedium
        )

        OutlinedTextField(
            value = duration,
            onValueChange = {
                duration = it
                durationError = false
            },
            label = { Text("Duração em minutos") },
            isError = durationError,
            supportingText = {
                if (durationError) {
                    Text("Introduz uma duração válida, maior que zero.")
                }
            },
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
            modifier = Modifier.fillMaxWidth(),
            singleLine = true
        )

        OutlinedTextField(
            value = description,
            onValueChange = { description = it },
            label = { Text("O que estudaste?") },
            modifier = Modifier.fillMaxWidth()
        )

        Button(
            onClick = {
                val minutes = validateDuration(duration)
                if (minutes == null) {
                    durationError = true
                } else {
                    durationError = false
                    onSave(minutes, description)
                }
            },
            enabled = addState != ResultWrapper.Loading,
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Guardar sessão")
        }

        when (addState) {
            ResultWrapper.Loading -> Text("A guardar...")
            is ResultWrapper.Success -> Text("Sessão guardada!")
            is ResultWrapper.Error -> Text(
                addState.message,
                color = MaterialTheme.colorScheme.error
            )
            null -> Unit
        }
    }
}
