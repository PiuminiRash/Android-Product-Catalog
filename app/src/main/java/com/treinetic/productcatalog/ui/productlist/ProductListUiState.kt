package com.treinetic.productcatalog.ui.productlist

import com.treinetic.productcatalog.data.model.Product
import com.treinetic.productcatalog.ui.common.DataError

sealed interface ProductListUiState {
    data object Loading : ProductListUiState

    data class Success(
        val products: List<Product>,
        val favoriteIds: Set<Int> = emptySet(),
        val isRefreshing: Boolean = false,
        val refreshError: DataError? = null,
    ) : ProductListUiState

    data object Empty : ProductListUiState

    data class Error(val error: DataError) : ProductListUiState
}
