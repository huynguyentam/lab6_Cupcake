package com.example.cupcake_app


import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.*
import androidx.compose.ui.unit.dp

@Composable
fun SummaryScreen(uiState: OrderUiState, onReset: () -> Unit) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally

    ) {
        CupcakeImage()
        Spacer(modifier = Modifier.height(16.dp))
        Text("Tóm tắt đơn hàng:", style = MaterialTheme.typography.titleLarge)
        Spacer(modifier = Modifier.height(8.dp))
        Text("Số lượng: ${uiState.quantity}")
        Text("Hương vị: ${uiState.flavor}")
        Text("Ngày giao: ${uiState.date}")
        Text("Giá: ${uiState.price}")
        Spacer(modifier = Modifier.height(16.dp))
        Button(onClick = onReset) {
            Text("Đặt lại đơn hàng")
        }
    }
}
