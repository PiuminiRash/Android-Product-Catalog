package com.treinetic.productcatalog.ui.productdetail

import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.treinetic.productcatalog.data.model.Product
import com.treinetic.productcatalog.data.repository.DefaultProductRepository
import com.treinetic.productcatalog.data.repository.ProductRepository
import com.treinetic.productcatalog.navigation.Screen
import com.treinetic.productcatalog.ui.common.DataError
import com.treinetic.productcatalog.ui.common.toDataError
import kotlin.coroutines.cancellation.CancellationException
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

sealed interface ProductDetailUiState {
    data object Loading : ProductDetailUiState
    data class Success(val product: Product) : ProductDetailUiState
    data object NotFound : ProductDetailUiState
    data class Error(val error: DataError) : ProductDetailUiState
}

class ProductDetailViewModel @JvmOverloads constructor(
    savedStateHandle: SavedStateHandle,
    private val repository: ProductRepository = DefaultProductRepository(),
) : ViewModel() {

    // Navigation puts the route argument into SavedStateHandle
    private val productId: Int = checkNotNull(savedStateHandle[Screen.ProductDetail.ARG_PRODUCT_ID])

    private val _uiState = MutableStateFlow<ProductDetailUiState>(ProductDetailUiState.Loading)
    val uiState: StateFlow<ProductDetailUiState> = _uiState.asStateFlow()

    init {
        load()
    }

    fun load() {
        _uiState.value = ProductDetailUiState.Loading
        viewModelScope.launch {
            _uiState.value = try {
                repository.getProductById(productId)
                    ?.let { ProductDetailUiState.Success(it) }
                    ?: ProductDetailUiState.NotFound
            } catch (e: CancellationException) {
                throw e
            } catch (e: Exception) {
                ProductDetailUiState.Error(e.toDataError())
            }
        }
    }
}
