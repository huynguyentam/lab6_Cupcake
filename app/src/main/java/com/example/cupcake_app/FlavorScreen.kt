package com.example.cupcake_app

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun FlavorScreen(onNext: (String) -> Unit) {
    val flavors = listOf("Vanilla", "Chocolate", "Red Velvet", "Carrot")
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.Center
    ) {
        CupcakeImage()
        Spacer(modifier = Modifier.height(16.dp))
        Text("Chọn hương vị cupcake:")
        Spacer(modifier = Modifier.height(8.dp))
        flavors.forEach { flavor ->
            Button(
                onClick = { onNext(flavor) },
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(vertical = 4.dp)
            ) {
                Text(flavor)
            }
        }
    }
}
