package com.example.quartaapp.domain.model

/**
 * Modelo de dados que representa um artigo/notícia obtido da API do Hacker News.
 */
data class Article(
    val title: String,          // Título do artigo
    val description: String?,   // Descrição ou texto do resumo (pode ser nulo)
    val imageUrl: String?,      // URL da imagem associada (opcional)
    val publishedAt: String,    // Data de publicação formatada
    val url: String             // URL original para leitura completa da notícia
)
