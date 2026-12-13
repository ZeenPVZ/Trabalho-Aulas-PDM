package com.example.segundaapp

import okhttp3.Call
import okhttp3.Callback
import okhttp3.OkHttpClient
import okhttp3.Request
import okhttp3.Response
import org.json.JSONObject
import java.io.IOException
import okhttp3.HttpUrl.Companion.toHttpUrl

/**
 * Repositório responsável por efetuar pedidos de rede assíncronos
 * utilizando OkHttp para consumir a API pública do Hacker News (Algolia).
 */
class ArticleRepository {
    private val client = OkHttpClient()

    /**
     * Carrega a lista de artigos da API com base numa query opcional.
     * Retorna o resultado através de um callback (Result<List<Article>>).
     */
    fun loadArticles(
        query: String?,
        onResult: (Result<List<Article>>) -> Unit
    ) {
        // Constrói o URL com os parâmetros de pesquisa e paginação
        val urlBuilder = "https://hn.algolia.com/api/v1/search_by_date"
            .toHttpUrl()
            .newBuilder()
            .addQueryParameter("tags", "story")
            .addQueryParameter("hitsPerPage", "20")

        if (!query.isNullOrBlank()) {
            urlBuilder.addQueryParameter("query", query)
        }

        val request = Request.Builder()
            .url(urlBuilder.build())
            .build()

        // Executa o pedido HTTP de forma assíncrona em background
        client.newCall(request).enqueue(object : Callback {
            override fun onFailure(call: Call, exception: IOException) {
                onResult(Result.failure(exception))
            }

            override fun onResponse(call: Call, response: Response) {
                response.use {
                    if (!response.isSuccessful) {
                        onResult(
                            Result.failure(
                                IOException("Erro HTTP ${response.code}")
                            )
                        )
                        return
                    }
                    try {
                        val responseBody = response.body?.string()
                            ?: throw IOException("A resposta está vazia.")

                        // Faz o parse do JSON retornado pela API
                        val hits = JSONObject(responseBody).getJSONArray("hits")

                        val articles = (0 until hits.length()).mapNotNull { index ->
                            val hit = hits.getJSONObject(index)
                            val title = hit.optString("title")
                                .takeIf { it.isNotBlank() && it != "null" }
                                ?: return@mapNotNull null
                            val objectId = hit.optString("objectID")
                            val storyUrl = hit.optString("url")
                                .takeIf { it.isNotBlank() && it != "null" }

                            Article(
                                title = title,
                                description = hit.optString("story_text")
                                    .takeIf { it.isNotBlank() && it != "null" },
                                imageUrl = null,
                                publishedAt = hit.optString("created_at"),
                                url = storyUrl
                                    ?: "https://news.ycombinator.com/item?id=$objectId"
                            )
                        }
                        onResult(Result.success(articles))
                    } catch (exception: Exception) {
                        onResult(Result.failure(exception))
                    }
                }
            }
        })
    }
}
