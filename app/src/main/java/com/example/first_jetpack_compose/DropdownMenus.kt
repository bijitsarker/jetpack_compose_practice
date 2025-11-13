package com.example.first_jetpack_compose


import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.width
import androidx.compose.material3.Button
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.ExposedDropdownMenuDefaults
import androidx.compose.material3.OutlinedCard
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateMapOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import kotlin.math.exp

@Preview
@Composable
fun DropdownMenus(modifier: Modifier = Modifier) {
    var outLine by remember { mutableStateOf("") }  // OutlineTextField
    var selected by remember { mutableStateOf(false) }
    var selected2 by remember { mutableStateOf(false) }
    val items = listOf("Man", "Animal", "Books", "Game", "Song", "Move", "Animation")
    val items2 = listOf("Man", "Animal", "Books", "Game", "Song", "Move", "Animation")
    val print = outLine.toDoubleOrNull()?: 0
    Column(
        modifier.fillMaxSize(),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        OutlinedTextField(
            value = outLine,
            onValueChange = { outLine = it },
            label = { Text("+Type...") })

        Row {
            Box {
                Button(onClick = { selected = true }) { Text("Menus") }
                DropdownMenu(
                    expanded = selected,
                    onDismissRequest = { selected = false }
                ) {
                    items.forEach { label ->
                        DropdownMenuItem(
                            text = {
                                Text(
                                    label,
                                    fontWeight = FontWeight.Bold,
                                    fontSize = 16.sp
                                )
                            },
                            onClick = { selected = true }
                        )
                    }
                }
            }
            Spacer(modifier.width(40.dp))
            Box(contentAlignment = Alignment.TopCenter) {
                Button(onClick = { selected2 = true }) { Text("Menus2") }
                DropdownMenu(
                    expanded = selected2,
                    onDismissRequest = { selected2 = false }
                ) {
                    items2.forEach { label2 ->
                        DropdownMenuItem(
                            text = { Text(label2) },
                            onClick = { selected2 = true }
                        )
                    }
                }
            }

        }
        Spacer(modifier.height(20.dp))
        Text("Result: $print")
    }
}

