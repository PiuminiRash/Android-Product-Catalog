package com.treinetic.productcatalog.data.repository

import com.treinetic.productcatalog.data.model.Product
import kotlinx.coroutines.flow.Flow

/**
 * Source of product data for the ViewModels. Screens always read the saved copy;
 * the refresh functions update that copy from the API.
 */
interface ProductRepository {

    val products: Flow<List<Product>>
    val favorites: Flow<List<Product>>
    val favoriteIds: Flow<Set<Int>>

    fun observeProduct(id: Int): Flow<Product?>

    suspend fun refreshProducts()

    suspend fun refreshProduct(id: Int)

    suspend fun toggleFavorite(id: Int)
}
