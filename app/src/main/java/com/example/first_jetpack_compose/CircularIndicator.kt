package com.example.practise_jetpackcompose


import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.size
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp

@Preview
@Composable
fun CircularIndicators(modifier: Modifier = Modifier) {
    var progress by remember { mutableStateOf(0f) }
    Column (modifier.fillMaxSize(),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ){
        CircularProgressIndicator(
            progress = progress,
            modifier.size(100.dp),
            color = Color.Blue,
            strokeWidth = 50.dp,

            )
        OutlinedTextField(
            value = progress.toString(),
            onValueChange = {
                progress = it.toFloatOrNull()?.coerceIn(0f, 1f) ?: 0f
            },
            label = { Text("Progress (0 to 1)") }
        )
    }
}
