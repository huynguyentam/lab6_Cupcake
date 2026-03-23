package com.example.cupcake_app

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun StartScreen(onNext: (Int) -> Unit) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.Center
    ) {
        CupcakeImage()
        Spacer(modifier = Modifier.height(16.dp))
        Text("Bạn muốn đặt bao nhiêu cupcake?")
        Spacer(modifier = Modifier.height(8.dp))
        Row {
            Button(onClick = { onNext(1) }) { Text("1") }
            Spacer(modifier = Modifier.width(8.dp))
            Button(onClick = { onNext(6) }) { Text("6") }
            Spacer(modifier = Modifier.width(8.dp))
            Button(onClick = { onNext(12) }) { Text("12") }
        }
    }
}
