package com.example.first_jetpack_compose

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.Button
import androidx.compose.material3.Divider
import androidx.compose.material3.Icon
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Preview
@Composable
fun CreateLazyColum(){
    var name by remember{ mutableStateOf("") }
    var names by remember{ mutableStateOf(listOf<String>()) }
    
    Column(modifier = Modifier
        .padding(32.dp)
        .fillMaxSize(),
        //horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Top
        ){

        Row(modifier = Modifier.fillMaxWidth()) {
            OutlinedTextField(
                value = name,
                onValueChange = {text -> name = text},
                label = { Text("+Search here........") },
                leadingIcon = { Icon(Icons.Default.Search, contentDescription = null) }
            )

            Button(onClick = {
                if (name.isNotBlank()){
                    names += name
                }
            },
                modifier = Modifier.padding(3.dp)
            ) { Text("Add")}
        }

        LazyColumn {
             items(names){ item ->
                 Text(text = item,
                     fontSize = 30.sp,
                     modifier = Modifier.padding(16.dp)
                     )
                 Divider()
             }
        }
    }
}