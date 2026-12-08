package com.treinetic.productcatalog.ui.common

import androidx.lifecycle.ViewModelProvider.AndroidViewModelFactory.Companion.APPLICATION_KEY
import androidx.lifecycle.viewmodel.CreationExtras
import com.treinetic.productcatalog.ProductCatalogApplication
import com.treinetic.productcatalog.data.repository.ProductRepository

/** The app-wide repository, for use inside ViewModel factories. */
val CreationExtras.productRepository: ProductRepository
    get() = (checkNotNull(this[APPLICATION_KEY]) as ProductCatalogApplication).productRepository
