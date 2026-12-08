package com.treinetic.productcatalog.data.remote

import retrofit2.http.GET
import retrofit2.http.Path
import retrofit2.http.Query

interface ProductApi {

    /** limit = 0 asks dummyjson for every product. */
    @GET("products")
    suspend fun getProducts(@Query("limit") limit: Int = 0): ProductsResponse

    @GET("products/{id}")
    suspend fun getProduct(@Path("id") id: Int): ProductDto
}
