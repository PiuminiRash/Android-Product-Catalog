package com.treinetic.productcatalog.data.repository

import com.treinetic.productcatalog.data.model.Product

/** Source of product data for the ViewModels. */
interface ProductRepository {

    suspend fun getProducts(): List<Product>

    /** Returns null when no product has this id. */
    suspend fun getProductById(id: Int): Product?
}
