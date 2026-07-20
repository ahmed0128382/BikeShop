package com.debi.bikeshop.features.home.presentation

import com.debi.bikeshop.features.home.domain.model.Bike

data class HomeUiState(
    val bikes: List<Bike> = emptyList(),
    val categories: List<String> = listOf("All", "Mountain", "Road", "Electric", "Accessory"),
    val selectedCategory: String = "All",
    val favoriteBikeIds: Set<String> = emptySet() // Ensure this exact line is present
)