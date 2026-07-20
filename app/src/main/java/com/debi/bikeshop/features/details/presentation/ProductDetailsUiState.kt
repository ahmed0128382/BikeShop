package com.debi.bikeshop.features.details.presentation

import com.debi.bikeshop.features.home.domain.model.Bike

data class ProductDetailsUiState(
    val bike: Bike? = null,
    val isLoading: Boolean = false,
    val errorMessage: String? = null
)