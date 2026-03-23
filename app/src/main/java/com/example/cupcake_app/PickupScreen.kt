package com.example.cupcake_app



import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun PickupScreen(onNext: (String) -> Unit) {
    val dates = listOf("Hôm nay", "Ngày mai", "Ngày kia")
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.Center
    ) {
        CupcakeImage()
        Spacer(modifier = Modifier.height(16.dp))
        Text("Chọn ngày giao hàng:")
        Spacer(modifier = Modifier.height(8.dp))
        dates.forEach { date ->
            Button(
                onClick = { onNext(date) },
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(vertical = 4.dp)
            ) {
                Text(date)
            }
        }
    }
}
