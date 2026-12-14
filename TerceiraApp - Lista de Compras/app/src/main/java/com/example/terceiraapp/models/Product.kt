package com.example.terceiraapp.models

/**
 * Modelo de dados representando um Produto dentro de um carrinho de compras.
 */
data class Product(
    var id: String? = null,
    var name: String? = null,
    var quantity: Double? = null,
    var checked: Boolean? = null
)
