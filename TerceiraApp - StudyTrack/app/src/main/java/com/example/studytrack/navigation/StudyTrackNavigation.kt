package com.example.studytrack.navigation

import android.net.Uri
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.studytrack.data.ResultWrapper
import com.example.studytrack.presentation.AccountEntryScreen
import com.example.studytrack.presentation.AccountFormScreen
import com.example.studytrack.presentation.StudyGoalRoute
import com.example.studytrack.presentation.WelcomeScreen
import com.example.studytrack.presentation.sessions.StudySessionHistoryRoute
import com.example.studytrack.presentation.sessions.StudySessionRoute
import com.example.studytrack.presentations.home.HomeScreen
import com.example.studytrack.presentations.subjects.SubjectsRoute
import com.example.studytrack.viewmodel.AuthViewModel
import com.example.studytrack.viewmodel.StudyGoalsViewModel
import com.example.studytrack.viewmodel.StudySessionsViewModel
import com.example.studytrack.viewmodel.SubjectsViewModel

// Reúne os nomes das rotas usadas pela navegação Compose.
private sealed class Screen(val route: String) {
    data object AccountEntry : Screen("account_entry")
    data object Login : Screen("login")
    data object Register : Screen("register")
    data object Home : Screen("home")
    data object Subjects : Screen("subjects")
    data object SessionHistory : Screen("history/{subjectId}") {
        fun createRoute(subjectId: String) = "history/${Uri.encode(subjectId)}"
    }
    data object AddSession : Screen("add_session/{subjectId}") {
        fun createRoute(subjectId: String) = "add_session/${Uri.encode(subjectId)}"
    }
    data object WeeklyGoal : Screen("goal/{subjectId}") {
        fun createRoute(subjectId: String) = "goal/${Uri.encode(subjectId)}"
    }
}

@Composable
// Organiza os destinos e liga as ações dos ecrãs ao controlador de navegação.
fun StudyTrackNavigation(
    authViewModel: AuthViewModel,
    subjectsViewModel: SubjectsViewModel,
    sessionsViewModel: StudySessionsViewModel,
    goalsViewModel: StudyGoalsViewModel
) {
    val navController = rememberNavController()
    val userId by authViewModel.userId.collectAsState()
    val currentUserId = userId
    val authState by authViewModel.operationState.collectAsState()
    val snackbarHostState = remember { SnackbarHostState() }
    val startRoute = if (currentUserId == null) Screen.AccountEntry.route else Screen.Home.route

    LaunchedEffect(authState) {
        if (authState is ResultWrapper.Success) {
            authViewModel.clearOperationState()
            navController.navigate(Screen.Home.route) {
                popUpTo(Screen.AccountEntry.route) { inclusive = true }
                launchSingleTop = true
            }
        }
    }

    Scaffold(
        snackbarHost = { SnackbarHost(snackbarHostState) }
    ) { innerPadding ->
        NavHost(
            navController = navController,
            startDestination = startRoute,
            modifier = Modifier.padding(innerPadding)
        ) {
            composable(Screen.AccountEntry.route) {
                AccountEntryScreen(
                    onLoginClick = { navController.navigate(Screen.Login.route) },
                    onRegisterClick = { navController.navigate(Screen.Register.route) }
                )
            }

            composable(Screen.Login.route) {
                AccountFormScreen(
                    isRegister = false,
                    isLoading = authState == ResultWrapper.Loading,
                    errorMessage = (authState as? ResultWrapper.Error)?.message,
                    onSubmit = authViewModel::signIn,
                    onBack = {
                        authViewModel.clearOperationState()
                        navController.popBackStack()
                    }
                )
            }

            composable(Screen.Register.route) {
                AccountFormScreen(
                    isRegister = true,
                    isLoading = authState == ResultWrapper.Loading,
                    errorMessage = (authState as? ResultWrapper.Error)?.message,
                    onSubmit = authViewModel::createAccount,
                    onBack = {
                        authViewModel.clearOperationState()
                        navController.popBackStack()
                    }
                )
            }

            composable(Screen.Home.route) {
                Column {
                    HomeScreen(
                        onSubjectsClick = {
                            navController.navigate(Screen.Subjects.route)
                        },
                        onSignOutClick = {
                            authViewModel.signOut()
                            navController.navigate(Screen.AccountEntry.route) {
                                popUpTo(Screen.Home.route) { inclusive = true }
                            }
                        }
                    )
                }
            }

            composable(Screen.Subjects.route) {
                Column {
                    TextButton(onClick = { navController.popBackStack() }) {
                        Text("Voltar")
                    }
                    if (currentUserId != null) {
                        SubjectsRoute(
                            userId = currentUserId,
                            viewModel = subjectsViewModel,
                            onSubjectClick = { subjectId ->
                                navController.navigate(Screen.SessionHistory.createRoute(subjectId))
                            }
                        )
                    } else {
                        Text("Inicia sessão para consultar as disciplinas.", Modifier.padding(16.dp))
                    }
                }
            }

            composable(Screen.SessionHistory.route) { entry ->
                val subjectId = entry.arguments?.getString("subjectId")
                if (currentUserId != null && subjectId != null) {
                    Column {
                        BackButton(navController)
                        Button(onClick = {
                            navController.navigate(Screen.AddSession.createRoute(subjectId))
                        }) { Text("Registar sessão") }
                        Button(onClick = {
                            navController.navigate(Screen.WeeklyGoal.createRoute(subjectId))
                        }) { Text("Definir objetivo semanal") }
                        StudySessionHistoryRoute(currentUserId, subjectId, sessionsViewModel)
                    }
                } else BackButton(navController)
            }

            composable(Screen.AddSession.route) { entry ->
                val subjectId = entry.arguments?.getString("subjectId")
                if (currentUserId != null && subjectId != null) {
                    Column {
                        BackButton(navController)
                        StudySessionRoute(currentUserId, subjectId, sessionsViewModel)
                    }
                } else BackButton(navController)
            }

            composable(Screen.WeeklyGoal.route) { entry ->
                val subjectId = entry.arguments?.getString("subjectId")
                if (currentUserId != null && subjectId != null) {
                    Column {
                        BackButton(navController)
                        StudyGoalRoute(currentUserId, subjectId, goalsViewModel, sessionsViewModel)
                    }
                } else BackButton(navController)
            }
        }
    }
}

@Composable
// Apresenta um botão que regressa ao destino anterior.
private fun BackButton(navController: NavHostController) {
    TextButton(onClick = { navController.popBackStack() }) {
        Text("Voltar")
    }
}
