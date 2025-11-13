package com.example.first_jetpack_compose


import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Call
import androidx.compose.material.icons.filled.Lock
import androidx.compose.material3.Icon
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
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
fun SimpleTextField(){
    var  pass by remember {mutableStateOf("")}
    var number by remember {mutableStateOf("")}
    Column (modifier = Modifier
        .fillMaxSize()
        .padding(30.dp)
        //.background(Color(0xFFCCC2DC)),
        ,horizontalAlignment = Alignment.CenterHorizontally
    ){
        OutlinedTextField(
            value = pass,
            onValueChange = {pass = it},
            label = { Text("+Enter a password") },
            placeholder = {Text("Enter a password:")},
            leadingIcon = { Icon(imageVector = Icons.Default.Lock, contentDescription = "Lock") }
        )
        Spacer(modifier = Modifier.height(20.dp))
        Text("Your password: $pass")
        Spacer(modifier = Modifier.height(20.dp))
        TextField(
            value = number,
            onValueChange = {number = it},
            label = {Text("+Enter your number")},
            placeholder = {Text("Enter yor number")},
            prefix = {Text("+088")},
            leadingIcon = { Icon(imageVector = Icons.Default.Call, contentDescription = "Call") }
        )
        Spacer(modifier = Modifier .height(20.dp))
        Text("Your Number: $number")

    }
}
