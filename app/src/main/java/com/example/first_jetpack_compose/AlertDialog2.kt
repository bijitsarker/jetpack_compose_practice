package com.example.practise_jetpackcompose


import androidx.compose.foundation.Image
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Info
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.tooling.preview.Preview

@OptIn(ExperimentalMaterial3Api::class)
@Preview
@Composable
fun MyAlertDialog() {

    var openAlertDialog by remember { mutableStateOf(false) }
    Button(onClick = {openAlertDialog = true}) {Text("Alert Dialog") }
    if (openAlertDialog){
        AlertDialog(

            icon = {Icon(imageVector = Icons.Default.Info, contentDescription = null)},
            onDismissRequest = { openAlertDialog = false },
            title = { Text("Delete File") },
            text = {Text("Are you sure you want deleted file")},
            confirmButton = { Button(onClick = {openAlertDialog = false }){Text("yes")} },
            dismissButton = {TextButton(onClick = {openAlertDialog = true }) {Text("No")}}
        )
    }
}