package com.example.first_jetpack_compose

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.ExperimentalAnimationApi
import androidx.compose.animation.core.tween
import androidx.compose.animation.slideInHorizontally
import androidx.compose.animation.slideInVertically
import androidx.compose.animation.slideOutHorizontally
import androidx.compose.animation.slideOutVertically
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp

@OptIn(ExperimentalAnimationApi::class)
@Preview
@Composable
fun SlideEffect(){
    var visible by remember{mutableStateOf(false)}
    Column(modifier = Modifier
        .padding(100.dp)
        .fillMaxSize(),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Bottom
    ) {
        Button(onClick = {visible = !visible}) { Text("Toggle Slide") }
    }
    Spacer(modifier = Modifier.height(30.dp))
    AnimatedVisibility(
        visible = visible,
        enter = slideInHorizontally(
            initialOffsetX = {fullWidth -> -fullWidth},
            animationSpec = tween (durationMillis = 1000)
        ),

        exit = slideOutHorizontally(
            targetOffsetX = {fullWidth -> fullWidth},
            animationSpec = tween(1000)
        )

    ) {
        Box(
            modifier = Modifier
                .size(200.dp, 200.dp)
                .background(Color.Red,
                    shape = CircleShape
                )
        )
        Spacer(Modifier.height(20.dp))
        AnimatedVisibility(
            visible = visible,
            enter = slideInVertically(
                initialOffsetY = {fullWidth -> -fullWidth},
                animationSpec = tween(1000)
            ),
            exit = slideOutVertically(
                targetOffsetY = {fullWidth -> fullWidth},
                animationSpec = tween(1000)
            )
        ) {
            Box(
                modifier = Modifier
                    .size(200.dp, 200.dp)
                    .background(
                        Color.Green,
                        shape = CircleShape
                    )
            )
        }

    }
}