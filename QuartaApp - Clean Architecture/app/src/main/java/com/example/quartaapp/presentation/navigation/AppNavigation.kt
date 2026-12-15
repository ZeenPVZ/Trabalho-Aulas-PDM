package com.example.quartaapp.presentation.navigation

import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavType
import androidx.navigation.navArgument
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TopAppBar
import androidx.compose.ui.Modifier
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.setValue
import androidx.compose.runtime.saveable.rememberSaveable
import android.content.Intent
import androidx.compose.ui.platform.LocalContext
import com.example.quartaapp.ArticlesViewModel
import com.example.quartaapp.presentation.detail.ArticleDetailView
import com.example.quartaapp.presentation.list.ArticleListView

/**
 * Definição das rotas de navegação da aplicação (Screen).
 */
sealed class Screen(val route: String) {
    object ArticleList : Screen("articles")

    object ArticleDetail : Screen("articleDetail/{articleIndex}") {
        fun createRoute(articleIndex: Int): String {
            return "articleDetail/$articleIndex"
        }
    }
}

/**
 * Componente principal de navegação que gere o NavHost, Scaffold,
 * Barra Superior (TopAppBar com partilha e favoritos) e Barra Inferior (NavigationBar).
 */
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ArticleNavigation(
    viewModel: ArticlesViewModel = viewModel()
) {
    val navController = rememberNavController()
    val uiState by viewModel.uiState.collectAsState()

    val backStackEntry by navController.currentBackStackEntryAsState()
    val context = LocalContext.current

    // Obtém o artigo selecionado com base no índice da rota atual
    val selectedArticle = backStackEntry
        ?.arguments
        ?.getInt("articleIndex")
        ?.let { uiState.articles.getOrNull(it) }

    val isBaseScreen =
        backStackEntry?.destination?.route == Screen.ArticleList.route

    val tabLabels = listOf("Destaques", "Tecnologia", "Ciencias")
    val tabSymbols = listOf("⭐", "T", "C")

    var selectedTab by rememberSaveable {
        mutableIntStateOf(0)
    }

    // Define a query da API com base na aba inferior selecionada
    val query = when (selectedTab) {
        0 -> null
        1 -> "technology"
        2 -> "science"
        else -> null
    }

    // Recarrega os artigos sempre que a aba selecionada muda
    LaunchedEffect(selectedTab) {
        viewModel.loadArticles(query)
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Text(if (isBaseScreen) "Radar Tech" else "Noticia")
                },
                navigationIcon = {
                    if (!isBaseScreen) {
                        TextButton(
                            onClick = { navController.popBackStack() }
                        ) {
                            Text("Voltar")
                        }
                    }
                },
                actions = {
                    // Ações de partilha e favoritos visíveis apenas nos detalhes do artigo
                    if (selectedArticle != null) {
                        TextButton(
                            onClick = {
                                val shareIntent = Intent(Intent.ACTION_SEND).apply {
                                    type = "text/plain"
                                    putExtra(
                                        Intent.EXTRA_TEXT,
                                        "${selectedArticle.title}\n${selectedArticle.url}"
                                    )
                                }
                                context.startActivity(
                                    Intent.createChooser(shareIntent, "Partilhar noticia")
                                )
                            }
                        ) {
                            Text("Partilhar")
                            TextButton(
                                onClick = {
                                    viewModel.toggleBookmark(selectedArticle.url)
                                }
                            ) {
                                val isBookmarked = selectedArticle.url in uiState.bookmarkedUrls
                                Text(if (isBookmarked) "Guardado" else "Guardar")
                            }
                        }
                    }
                }
            )
        },
        bottomBar = {
            // Barra de navegação inferior exibida apenas no ecrã principal (lista)
            if (isBaseScreen) {
                NavigationBar {
                    tabLabels.forEachIndexed { index, label ->
                        NavigationBarItem(
                            selected = selectedTab == index,
                            onClick = {
                                selectedTab = index
                            },
                            icon = {
                                Text(tabSymbols[index])
                            },
                            label = {
                                Text(label)
                            }
                        )
                    }
                }
            }
        }
    ) { innerPadding ->
        NavHost(
            navController = navController,
            startDestination = Screen.ArticleList.route,
            modifier = Modifier.padding(innerPadding)
        ) {
            composable(Screen.ArticleList.route) {
                ArticleListView(
                    articles = uiState.articles,
                    isLoading = uiState.isLoading,
                    errorMessage = uiState.errorMessage,
                    onRetry = { viewModel.loadArticles(query) },
                    onArticleClick = { index ->
                        navController.navigate(
                            Screen.ArticleDetail.createRoute(index)
                        )
                    }
                )
            }
            composable(
                route = Screen.ArticleDetail.route,
                arguments = listOf(
                    navArgument("articleIndex") {
                        type = NavType.IntType
                    }
                )
            ) { backStackEntry ->
                val articleIndex =
                    backStackEntry.arguments?.getInt("articleIndex")
                val article = articleIndex?.let {
                    uiState.articles.getOrNull(it)
                }
                if (article != null) {
                    ArticleDetailView(article = article)
                }
            }
        }
    }
}
