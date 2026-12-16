package com.example.quartaapp.data.datasource

import com.example.quartaapp.domain.model.Article
import okhttp3.Call
import okhttp3.Callback
import okhttp3.HttpUrl.Companion.toHttpUrl
import okhttp3.OkHttpClient
import okhttp3.Request
import okhttp3.Response
import org.json.JSONObject
import java.io.IOException
import javax.inject.Inject

/**
 * Fonte de dados remota que comunica com a API do Hacker News
 * e converte a resposta JSON numa lista de artigos.
 */
class ArticleRemoteDataSource @Inject constructor() {

    private val client = OkHttpClient()

    fun loadArticles(
        query: String?,
        onResult: (Result<List<Article>>) -> Unit
    ) {
        // Constrói o URL e acrescenta os parâmetros do pedido.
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

        // Executa o pedido em segundo plano, sem bloquear a interface.
        client.newCall(request).enqueue(object : Callback {
            override fun onFailure(call: Call, exception: IOException) {
                onResult(Result.failure(exception))
            }

            override fun onResponse(call: Call, response: Response) {
                response.use {
                    if (!response.isSuccessful) {
                        onResult(
                            Result.failure(IOException("Erro HTTP ${response.code}"))
                        )
                        return
                    }

                    try {
                        val responseBody = response.body?.string()
                            ?: throw IOException("A resposta está vazia.")

                        // Lê os artigos recebidos no array "hits" do JSON.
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
