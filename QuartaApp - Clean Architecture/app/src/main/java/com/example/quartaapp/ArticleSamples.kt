package com.example.quartaapp

import com.example.quartaapp.domain.model.Article

/**
 * Lista de artigos de exemplo estáticos utilizados para pré-visualizações (Previews)
 * ou como fallback caso a rede/API falhe.
 */
val sampleArticles = listOf(
    Article(
        title = "Exemplo",
        description = "Descricao do exemplo",
        imageUrl = null,
        publishedAt = "2026-01-01",
        url = "https://example.com/artigo"
    ),
    Article(
        title = "Exemplo2",
        description = "Descricao do exemplo",
        imageUrl = null,
        publishedAt = "2023-01-01",
        url = "https://example.com/artigo"
    )
)
