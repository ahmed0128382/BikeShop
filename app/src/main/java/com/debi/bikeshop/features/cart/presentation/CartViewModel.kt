package com.debi.bikeshop.features.cart.presentation

import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import javax.inject.Inject

@dagger.hilt.android.lifecycle.HiltViewModel
class CartViewModel @Inject constructor() : ViewModel() {

    private val _uiState = MutableStateFlow(CartUiState())
    val uiState: StateFlow<CartUiState> = _uiState.asStateFlow()

    fun updateQuantity(bikeId: String, increment: Boolean) {
        _uiState.update { state ->
            val updated = state.cartItems.mapNotNull { item ->
                if (item.bike.id == bikeId) {
                    val nextQty = if (increment) item.quantity + 1 else item.quantity - 1
                    if (nextQty > 0) item.copy(quantity = nextQty) else null
                } else item
            }
            calculatePricing(updated)
        }
    }

    private fun calculatePricing(items: List<CartItem>): CartUiState {
        val subtotal = items.sumOf { it.bike.price * it.quantity }
        val delivery = if (items.isEmpty()) 0.0 else 20.0
        return CartUiState(
            cartItems = items,
            subtotal = subtotal,
            deliveryFee = delivery,
            total = subtotal + delivery
        )
    }
}