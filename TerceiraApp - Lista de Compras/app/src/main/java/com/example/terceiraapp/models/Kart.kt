package com.example.terceiraapp.models

/**
 * Modelo de dados representando um Carrinho de Compras (Kart).
 */
data class Kart(
    var id: String? = null,
    var name: String? = null,
    var userIds: List<String>? = null
)
