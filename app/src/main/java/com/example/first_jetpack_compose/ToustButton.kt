package com.example.first_jetpack_compose


import android.widget.Toast
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
@Preview
@Composable
fun ButtonToast(modifier: Modifier = Modifier){
    Column(modifier.fillMaxSize(),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ){
        val context = LocalContext.current
        Button(
            onClick = { Toast.makeText(context, "Thanks for Clicking",
                Toast.LENGTH_LONG).show() }
        ){ Text("Click")}
        Spacer(modifier.height(20.dp))
        Button(onClick = {Toast.makeText(context, "Check your internet connection",
            Toast.LENGTH_LONG).show()}) {Text("Check") }
    }
}