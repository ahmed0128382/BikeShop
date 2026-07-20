package com.debi.bikeshop.features.details.presentation

import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.debi.bikeshop.features.home.domain.model.Bike
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class ProductDetailsViewModel @Inject constructor(
    savedStateHandle: SavedStateHandle
) : ViewModel() {

    private val bikeId: String = checkNotNull(savedStateHandle["bikeId"])

    private val _uiState = MutableStateFlow(ProductDetailsUiState())
    val uiState: StateFlow<ProductDetailsUiState> = _uiState.asStateFlow()

    init {
        loadBikeDetails()
    }

    private fun loadBikeDetails() {
        viewModelScope.launch {
            _uiState.update { it.copy(isLoading = true) }

            // Map the targeted ID to its dedicated unmanaged asset path string
            val mockBike = when (bikeId) {
                "1" -> Bike(
                    id = "1",
                    name = "S-Works Epic",
                    category = "Mountain",
                    price = 4500.0,
                    rating = 4.9,
                    imagePath = "bike1.png",
                    description = "Premium lightweight composite engineering crafted for maximum velocity and high structural efficiency on challenging cross-country trails."
                )
                "2" -> Bike(
                    id = "2",
                    name = "Tarmac SL8",
                    category = "Road",
                    price = 5200.0,
                    rating = 4.8,
                    imagePath = "helmet_product2.png",
                    description = "Aerodynamic, world-class racing machinery built to slice through headwinds and dominate structural alpine climbs with absolute precision."
                )
                "3" -> Bike(
                    id = "3",
                    name = "Tarmac ddd",
                    category = "Road",
                    price = 2555.0,
                    rating = 4.8,
                    imagePath = "bike_product3.png",
                    description = "Aerodynamic, world-class racing machinery built to slice through headwinds and dominate structural alpine climbs with absolute precision."
                )
                else -> Bike(
                    id = "4",
                    name = "Vado Turbo",
                    category = "Electric",
                    price = 3800.0,
                    rating = 4.7,
                    imagePath = "bike_product4.png",
                    description = "Intelligent pedal-assist integration matched with extended battery range, optimized for fluid urban transit and high comfort metrics."
                )
            }

            _uiState.update { it.copy(bike = mockBike, isLoading = false) }
        }
    }
}