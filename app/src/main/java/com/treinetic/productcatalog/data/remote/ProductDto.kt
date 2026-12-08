package com.treinetic.productcatalog.data.remote

import com.treinetic.productcatalog.data.model.Product

data class ProductsResponse(val products: List<ProductDto>?)

/** API shape. Every field is nullable because Gson does not enforce Kotlin null safety. */
data class ProductDto(
    val id: Int?,
    val title: String?,
    val description: String?,
    val category: String?,
    val price: Double?,
    val rating: Double?,
    val thumbnail: String?,
) {
    /** Returns null for items too broken to show. */
    fun toProduct(): Product? {
        if (id == null || title == null) return null
        return Product(
            id = id,
            title = title,
            description = description.orEmpty(),
            category = category.orEmpty(),
            price = price ?: 0.0,
            rating = rating ?: 0.0,
            thumbnail = thumbnail.orEmpty(),
        )
    }
}
