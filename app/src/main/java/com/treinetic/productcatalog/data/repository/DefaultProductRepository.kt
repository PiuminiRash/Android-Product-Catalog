package com.treinetic.productcatalog.data.repository

import com.treinetic.productcatalog.data.model.Product
import com.treinetic.productcatalog.data.remote.ProductApi
import com.treinetic.productcatalog.data.remote.RetrofitProvider
import java.net.HttpURLConnection.HTTP_NOT_FOUND
import retrofit2.HttpException

class DefaultProductRepository(
    private val api: ProductApi = RetrofitProvider.productApi,
) : ProductRepository {

    // Retrofit suspend functions already run off the main thread
    override suspend fun getProducts(): List<Product> =
        api.getProducts().products.orEmpty()
            .mapNotNull { it.toProduct() }
            .distinctBy { it.id }

    override suspend fun getProductById(id: Int): Product? =
        try {
            api.getProduct(id).toProduct()
        } catch (e: HttpException) {
            if (e.code() == HTTP_NOT_FOUND) null else throw e
        }
}
