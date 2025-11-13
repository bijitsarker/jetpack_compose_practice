package com.example.first_jetpack_compose


import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.width
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowDropDown
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.Button
import androidx.compose.material3.Divider
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberUpdatedState
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp

@Preview
@Composable
fun DropdownMenus2(modifier: Modifier = Modifier) {
    var selected by remember { mutableStateOf("") }
    var expanded1 by remember { mutableStateOf(false) }
    var expanded2 by remember { mutableStateOf(false) }

    val items2 = listOf("Red", "Green", "Blue", "Yellow", "Purple")
    Column(
        modifier.fillMaxSize(),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        OutlinedTextField(
            value = selected,
            onValueChange = { },
            label = { Text("+Search here.....") },
            leadingIcon = { Icon(Icons.Default.Search, contentDescription = null) }
        )
        Row {
            Box {
                Button(onClick = { expanded1 = true }) {
                    Text("Click1")
                    Icon(Icons.Default.ArrowDropDown, contentDescription = "")
                }
                DropdownMenu(
                    expanded = expanded1,
                    onDismissRequest = { expanded1 = false }
                ) {
                    items2.forEach { menus ->
                        DropdownMenuItem(
                            text = { Text(menus) },
                            onClick = { expanded1 = false }
                        )
                    }
                }
            }
            Spacer(modifier.width(40.dp))
            Box {
                Button(onClick = {expanded2 = true}) {
                    Text("Click2")
                    Icon(Icons.Default.ArrowDropDown, contentDescription = "")
                }
                DropdownMenu(
                    expanded = expanded2,
                    onDismissRequest = { expanded2 = false }
                ) {
                    DropdownMenuItem(
                        text = { Text("a") },
                        onClick = { expanded2 = false }
                    )
                    DropdownMenuItem(
                        text = { Text("b") },
                        onClick = { expanded2 = false }
                    )
                    DropdownMenuItem(
                        text = { Text("c") },
                        onClick = { expanded2 = false }
                    )
                    DropdownMenuItem(
                        text = { Text("d") },
                        onClick = { expanded2 = false }
                    )
                }
            }
        }
    }
}
