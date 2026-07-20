package com.debi.bikeshop.features.home.presentation

import androidx.lifecycle.ViewModel
import com.debi.bikeshop.features.home.domain.model.Bike
import com.debi.bikeshop.features.home.domain.repository.BikeRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

import javax.inject.Inject

// Combined UI state layout expected by HomeScreen


@HiltViewModel
class HomeViewModel @Inject constructor(
    private val bikeRepository: BikeRepository
) : ViewModel() {

    private val _uiState = MutableStateFlow(HomeUiState())
    val uiState: StateFlow<HomeUiState> = _uiState.asStateFlow()

    init {
        loadBikes()
    }

    private fun loadBikes() {
        val bikesList = bikeRepository.getBikes()
        _uiState.update { it.copy(bikes = bikesList) }
    }

    fun selectCategory(category: String) {
        _uiState.update { it.copy(selectedCategory = category) }
    }

    fun toggleFavorite(bikeId: String) {
        _uiState.update { state ->
            val updatedFavorites = if (state.favoriteBikeIds.contains(bikeId)) {
                state.favoriteBikeIds - bikeId
            } else {
                state.favoriteBikeIds + bikeId
            }
            state.copy(favoriteBikeIds = updatedFavorites)
        }
    }
}