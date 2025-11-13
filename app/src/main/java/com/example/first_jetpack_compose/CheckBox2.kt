package com.example.first_jetpack_compose


import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.wrapContentSize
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
fun SimpleCheckBox() {
    var Check1 by remember { mutableStateOf(false) }
    var Check2 by remember { mutableStateOf(false) }
    var Check3 by remember { mutableStateOf(false) }
    Box(modifier = Modifier.fillMaxSize().wrapContentSize(Alignment.Center))
    {
        Column {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Checkbox(
                    checked = Check1,
                    onCheckedChange = { Check1 = it },
                    colors = CheckboxDefaults.colors(
                        checkedColor = Color.Green
                    )
                )
                Text(if (Check1) "Show Option1" else "Hide Option1")
            }
            Row(verticalAlignment = Alignment.CenterVertically) {
                Checkbox(
                    checked = Check2,
                    onCheckedChange = { Check2 = it },
                    colors = CheckboxDefaults.colors(
                        checkedColor = Color.Green
                    )
                )
                Text(text = if (Check2) "Show Option2" else "Hide Option2")
            }
            Row(verticalAlignment = Alignment.CenterVertically) {
                Checkbox(
                    checked = Check3,
                    onCheckedChange = { Check3 = it },
                    colors = CheckboxDefaults.colors(
                        checkedColor = Color.Green
                    )
                )
                Text(text = if (Check3) "Show Option3" else "Hide Option3")
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun Preview() {
    SimpleCheckBox()
}