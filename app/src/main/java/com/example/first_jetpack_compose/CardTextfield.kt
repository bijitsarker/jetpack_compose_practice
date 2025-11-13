package com.example.card

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Call
import androidx.compose.material3.Icon
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.material3.contentColorFor
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.tooling.preview.Preview

@Preview
@Composable
fun CreateCardTextField(){
    var text by remember {mutableStateOf("")}
    OutlinedTextField(
        value = text,
        onValueChange = {text = it},
        label = {Text("+Enter your number...")},
        prefix = {Text("088+")},
        leadingIcon = {
            Icon(
                Icons.Default.Call,
                contentDescription = "Call")
        }
    )
}