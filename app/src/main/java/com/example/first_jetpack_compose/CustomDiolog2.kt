package com.example.practise_jetpackcompose


import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.filled.Share
import androidx.compose.material3.Button
import androidx.compose.material3.CenterAlignedTopAppBar
import androidx.compose.material3.Icon
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.window.Dialog

@Preview
@Composable
fun CustomDialog2(){
    var createDialog by remember { mutableStateOf(false) }

    Button(onClick = {createDialog = true}) { Text("Open Dialog")}

    if(createDialog){
        Dialog(onDismissRequest = {createDialog = false}) {
            Surface(modifier = Modifier
                .size(200.dp, 250.dp),
                shape = RoundedCornerShape(20.dp),

                ){
                Column(modifier = Modifier
                    .padding(10.dp),
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.Center
                ){
                    Row {
                        Icon(Icons.Default.Share, contentDescription = null)
                        Spacer(Modifier.width(8.dp))
                        Text("Place share your profile")
                    }
                    Spacer(Modifier.height(10.dp))
                    Icon(Icons.Default.Search, null)
                    Text(text = " Search your profile")
                    Spacer(Modifier.height(100.dp))
                    Row {
                        TextButton(onClick = {createDialog = false}) {
                            Text("Dismiss")}
                        Spacer(Modifier.width(30.dp))
                        TextButton(onClick = {createDialog = false}) {
                            Text("Confirm")}
                    }

                }
            }
        }
    }
}