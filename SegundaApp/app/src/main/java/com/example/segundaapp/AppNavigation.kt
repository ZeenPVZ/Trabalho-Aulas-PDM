package com.example.segundaapp

import androidx.compose.runtime.Composable
import androidx.navigation.NavType
import androidx.navigation.navArgument
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController

sealed class Screen(val route: String) {
    object ArticleList: Screen("articles")

    object ArticleDetail : Screen("articleDetail/{articleINdex}"){
        fun createRoute(articleIndex: Int): String{
            return "articleDetail/$articleIndex"
        }
    }
}

@Composable
fun ArticleNavigation(){
    val navController = rememberNavController()

    NavHost(
        navController=navController,
        startDestination = Screen.ArticleList.route
        ){
        composable(Screen.ArticleList.route){
            ArticleListView(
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
                sampleArticles.getOrNull(it)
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