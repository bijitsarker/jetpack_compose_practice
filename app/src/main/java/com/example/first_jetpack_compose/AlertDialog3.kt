package com.example.practise_jetpackcompose

import android.media.tv.AdRequest
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AccountBox
import androidx.compose.material.icons.filled.Email
import androidx.compose.material.icons.filled.Person
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.tooling.preview.Preview


@Composable
fun Alert(
    text: String,
    title: String,
    onDismissRequest: () -> Unit,
    icon: ImageVector,
    onConfirmButton: () -> Unit){
    AlertDialog(
        onDismissRequest = onDismissRequest,
        text = { Text(text) },
        title = { Text(title) },
        confirmButton = { TextButton(onClick = {onConfirmButton}) { Text("Confirm ")} },
        dismissButton = {TextButton(onClick = {onDismissRequest}) { Text("Dismiss")}}
    )
}
@Composable
fun OpenAlert(){
    var openDialog by remember{ mutableStateOf(false) }
    var openDialog2 by remember{ mutableStateOf(false) }
    var openDialog3 by remember{ mutableStateOf(false) }

    Button(onClick = {openDialog = true}) {Text("Click OpenDialog")}
    Button(onClick = {openDialog2 = true}) {Text("Click OpenDialog")}
    Button(onClick = {openDialog3 = true}) {Text("Click OpenDialog")}

    if(openDialog){
        Alert(
            onDismissRequest = { openDialog = false },
            text = "are you sure you delete the gmail! ",
            title = " delete gmail ",
            icon = Icons.Default.Email,
            onConfirmButton = {openDialog = false},

            )
    }
    if(openDialog2){
        Alert(
            onDismissRequest = { openDialog2 = false },
            text = "are you sure you delete the Account! ",
            title = " delete Account ",
            icon = Icons.Default.AccountBox,
            onConfirmButton = {openDialog2 = false},

            )
    }

    if(openDialog3){
        Alert(
            onDismissRequest = { openDialog3 = false },
            text = "you want to open facebook Account! ",
            title = " Open facebook Account ",
            icon = Icons.Default.Person,
            onConfirmButton = {openDialog3 = false},

            )
    }
}

@Preview
@Composable
fun PreviewAlert(){
    OpenAlert()
}