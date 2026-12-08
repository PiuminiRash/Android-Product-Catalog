package com.treinetic.productcatalog.ui.productlist

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import androidx.lifecycle.viewmodel.initializer
import androidx.lifecycle.viewmodel.viewModelFactory
import com.treinetic.productcatalog.data.repository.ProductRepository
import com.treinetic.productcatalog.ui.common.LoadStatus
import com.treinetic.productcatalog.ui.common.productRepository
import com.treinetic.productcatalog.ui.common.toDataError
import kotlin.coroutines.cancellation.CancellationException
import kotlinx.coroutines.Job
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class ProductListViewModel(
    private val repository: ProductRepository,
) : ViewModel() {

    private val loadStatus = MutableStateFlow(LoadStatus())

    // Saved products win over loading and error, which is what makes the app work offline
    val uiState: StateFlow<ProductListUiState> =
        combine(repository.products, repository.favoriteIds, loadStatus) { products, ids, status ->
            when {
                products.isNotEmpty() ->
                    ProductListUiState.Success(products, ids, status.isLoading, status.error)
                status.isLoading -> ProductListUiState.Loading
                status.error != null -> ProductListUiState.Error(status.error)
                else -> ProductListUiState.Empty
            }
        }.stateIn(viewModelScope, SharingStarted.Eagerly, ProductListUiState.Loading)

    private var refreshJob: Job? = null

    init {
        refresh()
    }

    /** Used on start, by pull-to-refresh and by the retry button. */
    fun refresh() {
        refreshJob?.cancel()
        loadStatus.value = LoadStatus()
        refreshJob = viewModelScope.launch {
            try {
                repository.refreshProducts()
                loadStatus.value = LoadStatus(isLoading = false)
            } catch (e: CancellationException) {
                throw e
            } catch (e: Exception) {
                loadStatus.value = LoadStatus(isLoading = false, error = e.toDataError())
            }
        }
    }

    fun onRefreshErrorShown() {
        loadStatus.update { it.copy(error = null) }
    }

    fun toggleFavorite(productId: Int) {
        viewModelScope.launch { repository.toggleFavorite(productId) }
    }

    companion object {
        val Factory = viewModelFactory {
            initializer { ProductListViewModel(productRepository) }
        }
    }
}
