package com.treinetic.productcatalog.data.local

import androidx.room.Entity
import androidx.room.PrimaryKey
import com.treinetic.productcatalog.data.model.Product

/** A saved product. The API id is the primary key, so a product is never stored twice. */
@Entity(tableName = "products")
data class ProductEntity(
    @PrimaryKey val id: Int,
    val title: String,
    val description: String,
    val category: String,
    val price: Double,
    val rating: Double,
    val thumbnail: String,
) {
    fun toProduct() = Product(id, title, description, category, price, rating, thumbnail)
}

fun Product.toEntity() =
    ProductEntity(id, title, description, category, price, rating, thumbnail)

/** Kept in its own table so refreshing products never loses favorites. */
@Entity(tableName = "favorites")
data class FavoriteEntity(
    @PrimaryKey val productId: Int,
)
