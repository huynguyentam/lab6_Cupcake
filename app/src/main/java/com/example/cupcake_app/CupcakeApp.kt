package com.example.cupcake_app

import androidx.compose.runtime.*
import androidx.lifecycle.viewmodel.compose.viewModel

@Composable
fun CupcakeApp(viewModel: CupcakeViewModel = viewModel()) {
    var screen by remember { mutableStateOf(0) }
    val uiState by viewModel.uiState.collectAsState()

    when (screen) {
        0 -> StartScreen { quantity ->
            viewModel.setQuantity(quantity)
            screen = 1
        }
        1 -> FlavorScreen { flavor ->
            viewModel.setFlavor(flavor)
            screen = 2
        }
        2 -> PickupScreen { date ->
            viewModel.setDate(date)
            viewModel.calculatePrice()
            screen = 3
        }
        3 -> SummaryScreen(uiState) {
            viewModel.resetOrder()
            screen = 0
        }
    }
}
