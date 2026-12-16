package com.example.quartaapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.viewModels
import com.example.quartaapp.presentation.navigation.ArticleNavigation
import com.example.quartaapp.presentation.viewmodel.ArticlesViewModel
import com.example.quartaapp.ui.theme.QuartaAppTheme
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class MainActivity : ComponentActivity() {
    private val articlesViewModel: ArticlesViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContent {
            QuartaAppTheme {
                ArticleNavigation(viewModel = articlesViewModel)
            }
        }
    }
}
