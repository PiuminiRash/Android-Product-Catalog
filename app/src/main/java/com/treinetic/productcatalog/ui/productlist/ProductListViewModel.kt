package com.treinetic.productcatalog.ui.productlist

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.treinetic.productcatalog.data.repository.DefaultProductRepository
import com.treinetic.productcatalog.data.repository.ProductRepository
import com.treinetic.productcatalog.ui.common.toDataError
import kotlin.coroutines.cancellation.CancellationException
import kotlinx.coroutines.Job
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class ProductListViewModel @JvmOverloads constructor(
    private val repository: ProductRepository = DefaultProductRepository(),
) : ViewModel() {

    private val _uiState = MutableStateFlow<ProductListUiState>(ProductListUiState.Loading)
    val uiState: StateFlow<ProductListUiState> = _uiState.asStateFlow()

    private var loadJob: Job? = null

    init {
        load()
    }

    /** Full load with a spinner. Used on start and by the retry button. */
    fun load() {
        _uiState.value = ProductListUiState.Loading
        fetch()
    }

    /** Pull-to-refresh: keeps the current list on screen while loading. */
    fun refresh() {
        _uiState.update { state ->
            when (state) {
                is ProductListUiState.Success -> state.copy(isRefreshing = true, refreshError = null)
                is ProductListUiState.Empty -> ProductListUiState.Empty(isRefreshing = true)
                else -> ProductListUiState.Loading
            }
        }
        fetch()
    }

    fun onRefreshErrorShown() {
        _uiState.update { state ->
            if (state is ProductListUiState.Success) state.copy(refreshError = null) else state
        }
    }

    private fun fetch() {
        loadJob?.cancel()
        loadJob = viewModelScope.launch {
            try {
                val products = repository.getProducts()
                _uiState.value = if (products.isEmpty()) {
                    ProductListUiState.Empty()
                } else {
                    ProductListUiState.Success(products)
                }
            } catch (e: CancellationException) {
                throw e
            } catch (e: Exception) {
                _uiState.update { state ->
                    if (state is ProductListUiState.Success) {
                        state.copy(isRefreshing = false, refreshError = e.toDataError())
                    } else {
                        ProductListUiState.Error(e.toDataError())
                    }
                }
            }
        }
    }
}
