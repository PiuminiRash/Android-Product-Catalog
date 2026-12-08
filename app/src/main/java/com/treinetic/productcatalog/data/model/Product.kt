package com.treinetic.productcatalog.data.model

/** A product as the app uses it. */
data class Product(
    val id: Int,
    val title: String,
    val description: String,
    val category: String,
    val price: Double,
    val rating: Double,
    val thumbnail: String,
)
