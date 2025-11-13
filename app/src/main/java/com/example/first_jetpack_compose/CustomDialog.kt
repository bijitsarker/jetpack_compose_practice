package com.example.practise_jetpackcompose


import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Info
import androidx.compose.material3.Button
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.window.Dialog

@Preview
@Composable
fun CustomDialog(){
    var openDialog by remember {mutableStateOf(false)}

    Button(onClick = {openDialog = true}) {Text("Custom Dialog") }
    if(openDialog){
        Dialog(onDismissRequest = {openDialog = false}) {
            Surface(modifier = Modifier
                .size(200.dp, 200.dp),
                shape = RoundedCornerShape(12.dp),
                tonalElevation = 8.dp,

                ) {
                Column(Modifier.
                fillMaxSize(),
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.Center
                ){
                    Icon(imageVector = Icons.Default.Info, contentDescription = "icons",
                        tint = MaterialTheme.colorScheme.primary,
                        modifier = Modifier.size(48.dp)
                    )
                    Text("This is a simple custom dialog")
                    Spacer(Modifier.height(20.dp))
                    Button(onClick = {openDialog = false}) {Text("Close") }
                }



            }
        }
    }
}