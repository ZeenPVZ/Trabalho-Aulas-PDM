package com.example.segundaapp

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

/**
 * Ecrã de detalhes que apresenta a informação completa de um artigo selecionado.
 */
@Composable
fun ArticleDetailView(article: Article) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {
        Text(article.title)

        Text(
            text = article.description ?: "Sem descricao",
            modifier = Modifier.padding(top = 12.dp)
        )

        Text(
            text = "Publicado em: ${article.publishedAt}",
            modifier = Modifier.padding(top = 12.dp)
        )
    }
}
