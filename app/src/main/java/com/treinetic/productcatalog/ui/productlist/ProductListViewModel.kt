package com.treinetic.productcatalog.ui.productlist

import androidx.lifecycle.ViewModel
import com.treinetic.productcatalog.data.model.Product
import com.treinetic.productcatalog.data.repository.ProductRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow

class ProductListViewModel @JvmOverloads constructor(
    repository: ProductRepository = ProductRepository(),
) : ViewModel() {

    private val _products = MutableStateFlow(repository.getProducts())
    val products: StateFlow<List<Product>> = _products.asStateFlow()
}
