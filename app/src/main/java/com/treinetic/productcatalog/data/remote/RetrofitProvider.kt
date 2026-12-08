package com.treinetic.productcatalog.data.remote

import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

/** Builds the single Retrofit service. Hilt takes over this job in Task 4. */
object RetrofitProvider {

    private const val BASE_URL = "https://dummyjson.com/"

    val productApi: ProductApi by lazy {
        Retrofit.Builder()
            .baseUrl(BASE_URL)
            .addConverterFactory(GsonConverterFactory.create())
            .build()
            .create(ProductApi::class.java)
    }
}
