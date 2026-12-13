package com.example.segundaapp

import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavType
import androidx.navigation.navArgument
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController

sealed class Screen(val route: String) {
    object ArticleList: Screen("articles")

    object ArticleDetail : Screen("articleDetail/{articleIndex}"){
        fun createRoute(articleIndex: Int): String{
            return "articleDetail/$articleIndex"
        }
    }
}

@Composable
fun ArticleNavigation(
    viewModel: ArticlesViewModel = viewModel()
){
    val navController = rememberNavController()
    val uiState by viewModel.uiState.collectAsState()
    val articles = uiState.articles.ifEmpty { sampleArticles }

    NavHost(
        navController=navController,
        startDestination = Screen.ArticleList.route
        ){
        composable(Screen.ArticleList.route){
            ArticleListView(
                articles = articles,
                isLoading = uiState.isLoading,
                errorMessage = uiState.errorMessage,
                onRetry = { viewModel.loadArticles() },
                onArticleClick ={index ->
                    navController.navigate(
                        Screen.ArticleDetail.createRoute(index)
                    )
                }
            )
        }
        composable(
            route = Screen.ArticleDetail.route,
            arguments = listOf(
                navArgument("articleIndex"){
                    type = NavType.IntType
                }
            )
        ){ backStackEntry ->
            val articleIndex =
                backStackEntry.arguments?.getInt("articleIndex")

            val article = articleIndex?.let{
                articles.getOrNull(it)
            }

            if(article !=null){
                ArticleDetailView(
                    article = article,
                    onBack={navController.popBackStack()}
                )
            }

        }
    }
}