package com.treinetic.productcatalog

import android.app.Application
import coil.ImageLoader
import coil.ImageLoaderFactory
import com.treinetic.productcatalog.data.local.ProductDatabase
import com.treinetic.productcatalog.data.remote.RetrofitProvider
import com.treinetic.productcatalog.data.repository.DefaultProductRepository
import com.treinetic.productcatalog.data.repository.ProductRepository

/** Creates the shared objects by hand. Hilt takes over this job in Task 4. */
class ProductCatalogApplication : Application(), ImageLoaderFactory {

    val productRepository: ProductRepository by lazy {
        DefaultProductRepository(
            api = RetrofitProvider.productApi,
            dao = ProductDatabase.create(this).productDao(),
        )
    }

    // Keep downloaded images on disk even if the server says not to, so they show offline
    override fun newImageLoader(): ImageLoader =
        ImageLoader.Builder(this).respectCacheHeaders(false).build()
}
