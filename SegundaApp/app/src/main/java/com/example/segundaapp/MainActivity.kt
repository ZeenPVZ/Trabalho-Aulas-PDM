package com.example.segundaapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import com.example.segundaapp.ui.theme.SegundaAppTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            SegundaAppTheme {
                var selectedArticleIndex by remember { mutableStateOf<Int?>(null) }
                val articles = sampleArticles

                val index = selectedArticleIndex
                if (index != null && index in articles.indices) {
                    ArticleDetailView(
                        article = articles[index],
                        onBack = { selectedArticleIndex = null }
                    )
                } else {
                    ArticleListView(
                        articles = articles,
                        onArticleClick = { clickedIndex ->
                            selectedArticleIndex = clickedIndex
                        }
                    )
                }
            }
        }
    }
}

