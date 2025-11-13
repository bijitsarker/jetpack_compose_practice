package com.example.first_jetpack_compose


import android.os.Bundle
import android.widget.CheckBox
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Checkbox
import androidx.compose.material3.CheckboxDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview


@Composable
fun SimpleBox(){
    var check1 by remember {mutableStateOf(false)}
    var check2 by remember {mutableStateOf(false)}
    var check3 by remember {mutableStateOf(false)}
    Column{
        Row(verticalAlignment = Alignment.CenterVertically){
            Checkbox(
                checked = check1,
                onCheckedChange = {check1 = it},
                colors = CheckboxDefaults.colors(
                    checkedColor = Color.Green)
            )
            Text("Option 1")
        }
    }
}



@Preview(showBackground = true)
@Composable
fun PreviewBox() {
    SimpleBox()
}