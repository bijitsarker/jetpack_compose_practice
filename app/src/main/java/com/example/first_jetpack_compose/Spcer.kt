package com.example.first_jetpack_compose


import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Snackbar
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.AlignmentLine
import androidx.compose.ui.layout.ModifierLocalBeyondBoundsLayout
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp



@Composable
fun Spacer(){
    Column(modifier = Modifier
        .fillMaxSize()
        .padding(25.dp)
        .background(Color.Green),
        horizontalAlignment = Alignment.CenterHorizontally
    ){  Snackbar(){
        Text("Hello jetpack compose",
            modifier = Modifier.clickable{}
        )}
        Spacer(modifier = Modifier.height(20.dp))
        Snackbar(){
            Text("Hello kotlin", Modifier.clickable{}
            )}
        Spacer(modifier = Modifier.height(20.dp))
        Snackbar(){Text("Hello C++",
            Modifier.clickable{}
        )}

        Button(onClick = {}) {Text("Button1")}
        Spacer(Modifier.height(20.dp))
        Button(onClick = {}) {Text("Button2") }

    }
}

@Preview(showBackground = true)
@Composable
fun PreviewSpacer() {
    Spacer()

}