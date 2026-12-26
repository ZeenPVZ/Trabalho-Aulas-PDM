package com.example.studytrack

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.viewModels
import com.example.studytrack.navigation.StudyTrackNavigation
import com.example.studytrack.ui.theme.StudyTrackTheme
import com.example.studytrack.viewmodel.SubjectsViewModel
import com.example.studytrack.viewmodel.StudySessionsViewModel
import com.example.studytrack.viewmodel.StudyGoalsViewModel
import com.example.studytrack.viewmodel.AuthViewModel
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
// Ponto de entrada da interface Android. Inicializa o tema e apresenta a navegação Compose.
class MainActivity : ComponentActivity() {

    // ViewModels responsáveis pelos dados da aplicação
    private val subjectsViewModel: SubjectsViewModel by viewModels()

    private val sessionsViewModel: StudySessionsViewModel by viewModels()

    private val goalsViewModel: StudyGoalsViewModel by viewModels()

    private val authViewModel: AuthViewModel by viewModels()

    // Cria a interface quando a Activity é iniciada.
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContent {
            StudyTrackTheme {

                StudyTrackNavigation(
                    authViewModel = authViewModel,
                    subjectsViewModel = subjectsViewModel,
                    sessionsViewModel = sessionsViewModel,
                    goalsViewModel = goalsViewModel
                )

            }
        }
    }
}