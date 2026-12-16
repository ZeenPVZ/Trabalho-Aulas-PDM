package com.example.quartaapp.presentation.list

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.quartaapp.domain.model.Article
import com.example.quartaapp.sampleArticles
import com.example.quartaapp.presentation.viewmodel.ArticlesLoadState

/**
 * Ecrã de listagem de artigos, que gere estados de carregamento,
 * erros com retry e exibição em lista rolável (LazyColumn).
 */
@Composable
fun ArticleListView(
    loadState: ArticlesLoadState,
    onRetry: () -> Unit = {},
    onArticleClick: (Int) -> Unit = {}
) {
    when (loadState) {
        ArticlesLoadState.Loading -> {
            Text("A carregar notícias...")
        }

        is ArticlesLoadState.Error -> {
            Column {
                Text(loadState.message)
                Button(onClick = onRetry) {
                    Text("Tente novamente")
                }
            }
        }

        is ArticlesLoadState.Success -> {
            if (loadState.articles.isEmpty()) {
                Text("Não foram encontradas notícias")
            } else {
                LazyColumn {
                    itemsIndexed(loadState.articles) { index, article ->
                        ArticleRow(
                            article = article,
                            onClick = { onArticleClick(index) }
                        )
                    }
                }
            }
        }
    }
}

/**
 * Componente individual de linha para cada artigo apresentado num Card.
 */
@Composable
fun ArticleRow(
    article: Article,
    onClick: () -> Unit
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .clickable(onClick = onClick)
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text(
                text = article.title,
                style = MaterialTheme.typography.titleMedium
            )
            Text(
                text = article.description ?: "Sem descricao",
                modifier = Modifier.padding(top = 8.dp)
            )
            Text(
                text = article.publishedAt,
                modifier = Modifier.padding(top = 8.dp)
            )
        }
    }
}
