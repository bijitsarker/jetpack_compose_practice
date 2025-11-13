package com.example.first_jetpack_compose

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier

@Composable
fun Hoisting(      //StateHoisting........
    value: String,
    onValueChange: (String) -> Unit
){
    Box(modifier = Modifier
        .fillMaxSize(),
        contentAlignment = Alignment.Center
    ){
        TextField(
            value = value,
            onValueChange = onValueChange,
            label = { Text("Enter your name") }
        )
    }
}

@Composable
fun StateHoisting(){
    var count by remember { mutableStateOf("") }

    Hoisting(             //cal Hoisting
        value = count,
        onValueChange = { count = it }
    )
}