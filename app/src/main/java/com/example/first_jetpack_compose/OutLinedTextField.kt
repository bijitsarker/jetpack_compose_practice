package com.example.first_jetpack_compose


import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Lock
import androidx.compose.material.icons.filled.Send
import androidx.compose.material3.Icon
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextFieldColors
import androidx.compose.material3.TextFieldDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.material3.OutlinedTextField

import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp


@Preview
@Composable
fun OutlineText(){
    var name by remember {mutableStateOf("")}
    Column(modifier = Modifier
        .fillMaxSize()
        .padding(30.dp)
        .background(Color(0xFFCCC2DC), shape = RoundedCornerShape(20.dp)),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ){
        OutlinedTextField(
            value = name,
            onValueChange = {newText -> name = newText },
            label = {Text("|Enter Your Name")},
            shape = RoundedCornerShape(10.dp),
            prefix = {Text("Name:")},
            textStyle = TextStyle(
                fontWeight = FontWeight.Bold,
            ),
            colors = TextFieldDefaults.colors(

                focusedContainerColor  = Color(0xFFD0BCFF),
                unfocusedContainerColor = Color(0xFF625b71),
                unfocusedIndicatorColor = Color.Black,
            ),
            leadingIcon = { Icon(imageVector = Icons.Default.Lock, contentDescription = "Lock") }
        )
        Spacer(modifier = Modifier.height(20.dp))
        Text("Your Name is $name ")
    }
}

@Preview(showBackground = true)
@Composable
fun PreviewOutlineTextField(){
    OutlineText()
}