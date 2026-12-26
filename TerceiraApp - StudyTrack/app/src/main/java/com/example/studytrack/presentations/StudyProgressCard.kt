package com.example.studytrack.presentation

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.tooling.preview.Preview
import com.example.studytrack.domain.StudyProgress

@Composable
// Apresenta visualmente os minutos estudados e o progresso face à meta.
fun StudyProgressCard(
    progress: StudyProgress
) {
    Card(
        modifier = Modifier.fillMaxWidth()
    ) {
        Column(
            modifier = Modifier.padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Text(
                text = "Progresso semanal",
                style = MaterialTheme.typography.titleLarge
            )

            Text(
                text = "${progress.minutesStudied} de ${progress.targetMinutes} minutos"
            )

            LinearProgressIndicator(
                progress = { progress.fraction },
                modifier = Modifier.fillMaxWidth()
            )

            Text(
                text = "${(progress.fraction * 100).toInt()}% concluído"
            )
        }
    }
}
@Preview(showBackground = true)
@Composable
// Permite visualizar o cartão no editor do Android Studio.
fun StudyProgressCardPreview() {
    MaterialTheme {
        StudyProgressCard(
            progress = StudyProgress(
                minutesStudied = 90,
                targetMinutes = 120,
                fraction = 0.75f
            )
        )
    }
}