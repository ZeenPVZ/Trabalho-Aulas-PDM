package com.example.studytrack.presentation.subjects

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.studytrack.data.ResultWrapper
import com.example.studytrack.model.Subject
import androidx.compose.foundation.clickable
import com.example.studytrack.presentation.components.ResultContent

@Composable
// Apresenta o formulário e a lista de disciplinas.
fun SubjectsScreen(
    state: ResultWrapper<List<Subject>>,
    addState: ResultWrapper<Unit>?,
    onAddSubject: (String) -> Unit,
    onSubjectClick: (String) -> Unit,
    onRetry: () -> Unit
) {
    // Guarda o texto que está a ser introduzido no campo do nome.
    var name by rememberSaveable { mutableStateOf("") }

    LaunchedEffect(addState) {
        if (addState is ResultWrapper.Success) {
            name = ""
        }
    }

    Column(
        modifier = Modifier.fillMaxSize().padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Text(
            text = "As minhas disciplinas",
            style = MaterialTheme.typography.headlineMedium
        )

        OutlinedTextField(
            value = name,
            onValueChange = { name = it },
            label = { Text("Nome da disciplina") },
            modifier = Modifier.fillMaxWidth()
        )

        Button(
            onClick = { onAddSubject(name.trim()) },
            enabled = name.isNotBlank() && addState != ResultWrapper.Loading
        ) {
            Text("Adicionar disciplina")
        }

        if (addState is ResultWrapper.Error) {
            Text(addState.message, color = MaterialTheme.colorScheme.error)
        }

        ResultContent(
            state = state,
            onRetry = onRetry
        ) { subjects ->

            if (subjects.isEmpty()) {
                Text("Ainda não tens disciplinas.")
            } else {
                LazyColumn {
                    items(subjects, key = { it.id }) { subject ->

                        Card(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(vertical = 4.dp)
                                .clickable {
                                    onSubjectClick(subject.id)
                                }
                        ) {
                            Text(
                                text = subject.name,
                                modifier = Modifier.padding(16.dp)
                            )
                        }
                    }
                }
            }
        }
    }
}