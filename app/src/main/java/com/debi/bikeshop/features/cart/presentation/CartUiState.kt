package com.debi.bikeshop.features.cart.presentation

import com.debi.bikeshop.features.home.domain.model.Bike

data class CartItem(
    val bike: Bike,
    val quantity: Int
)

data class CartUiState(
    val cartItems: List<CartItem> = emptyList(),
    val subtotal: Double = 0.0,
    val deliveryFee: Double = 20.0,
    val total: Double = 0.0
)