package com.treinetic.productcatalog.ui.favorites

import com.treinetic.productcatalog.FakeProductRepository
import com.treinetic.productcatalog.MainDispatcherRule
import com.treinetic.productcatalog.product
import org.junit.Assert.assertEquals
import org.junit.Rule
import org.junit.Test

class FavoritesViewModelTest {

    @get:Rule
    val mainDispatcherRule = MainDispatcherRule()

    private val repository = FakeProductRepository().apply { saved.value = listOf(product(1)) }

    @Test
    fun noFavorites_isEmpty() {
        assertEquals(FavoritesUiState.Empty, FavoritesViewModel(repository).uiState.value)
    }

    @Test
    fun toggle_addsThenRemoves() {
        val viewModel = FavoritesViewModel(repository)
        viewModel.toggleFavorite(1)
        assertEquals(FavoritesUiState.Success(listOf(product(1))), viewModel.uiState.value)
        viewModel.toggleFavorite(1)
        assertEquals(FavoritesUiState.Empty, viewModel.uiState.value)
    }
}
