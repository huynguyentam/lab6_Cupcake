package com.example.cupcake_app

import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow

data class OrderUiState(
    val quantity: Int = 0,
    val flavor: String = "",
    val date: String = "",
    val price: String = ""
)

class CupcakeViewModel : ViewModel() {
    private val _uiState = MutableStateFlow(OrderUiState())
    val uiState: StateFlow<OrderUiState> = _uiState

    fun setQuantity(quantity: Int) {
        _uiState.value = _uiState.value.copy(quantity = quantity)
    }

    fun setFlavor(flavor: String) {
        _uiState.value = _uiState.value.copy(flavor = flavor)
    }

    fun setDate(date: String) {
        _uiState.value = _uiState.value.copy(date = date)
    }

    fun calculatePrice() {
        val price = _uiState.value.quantity * 2 // Mỗi cái 2$
        _uiState.value = _uiState.value.copy(price = "$${price}")
    }

    fun resetOrder() {
        _uiState.value = OrderUiState()
    }
}