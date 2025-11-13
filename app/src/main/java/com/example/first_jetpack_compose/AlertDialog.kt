package com.example.practise_jetpackcompose

import androidx.compose.foundation.layout.Column
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.Info
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collection.mutableVectorOf
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.tooling.preview.Preview

@Composable
fun AlertDialogExample(
    text: String,
    title: String,
    icon: ImageVector,
    onDismissRequest: () -> Unit,
    onConfirmButton: () -> Unit
) {
    AlertDialog(
        onDismissRequest = onDismissRequest,
        confirmButton = {
            TextButton(onClick = {onConfirmButton()}) {Text("Confirm") }
        },
        dismissButton = {
            TextButton(onClick = {onDismissRequest()}) { Text("Dismiss")}
        },
        title = {Text(title)},
        text = {Text(text)}
    )
}
@Composable
fun AlertDialog2() {
    var openDeleteDialog by remember { mutableStateOf(false) }
    var openExitDialog by remember { mutableStateOf(false) }
    Column {
        Button(onClick = { openDeleteDialog = true }) { Text("Delete Alert Dialog") }
        Button(onClick = { openExitDialog = true }) { Text("Exit Alert Dialog") }

        if (openDeleteDialog) {
            AlertDialogExample(
                onDismissRequest = { openDeleteDialog = false },
                text = "Do you want to confirm?",
                title = "Confirmation",
                icon = Icons.Default.Info,
                onConfirmButton = {
                    openDeleteDialog = false
                }
            )
        }
    }

    if (openExitDialog){
        AlertDialogExample(
            text = "Are you sure you want to exit this file?",
            title = "Exit File",
            icon = Icons.Default.Delete,
            onDismissRequest = {openExitDialog = false},
            onConfirmButton = {
                openExitDialog = false
            }
        )
    }
}


@Preview(showBackground = true)
@Composable
fun PreviewAlertDialog2(){
    AlertDialog2()
}

