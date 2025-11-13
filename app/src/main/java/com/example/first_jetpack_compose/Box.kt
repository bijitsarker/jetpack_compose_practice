package com.example.first_jetpack_compose


import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.layout.ModifierLocalBeyondBoundsLayout
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp






@Composable
fun BoxThem() {
    Box(
        modifier = Modifier
            .fillMaxSize(),
        contentAlignment = Alignment.Center
    ){
        Box(modifier = Modifier
            .height(500.dp)
            .width(400.dp)
            .background(Color.Yellow, shape = RoundedCornerShape(50.dp)),
            contentAlignment = Alignment.Center
        ){
            Box(modifier = Modifier
                .height(400.dp)
                .width(300.dp)
                .background(Color.Green, shape = RoundedCornerShape(50.dp)),
                contentAlignment = Alignment.Center
            ){
                Box(
                    modifier = Modifier
                        .height(300.dp)
                        .width(200.dp)
                        .background(Color.Red, shape = RoundedCornerShape(50.dp)),
                    contentAlignment = Alignment.Center
                ){
                    Box(
                        modifier = Modifier
                            .height(200.dp)
                            .width(100.dp)
                            .clip(RoundedCornerShape(50.dp)),
                        contentAlignment = Alignment.Center
                    ){
                        Image(
                            painter = painterResource(id= R.drawable.myimage3),
                            contentDescription = "My photo",
                            modifier = Modifier
                                .fillMaxSize()
                                .clip(RoundedCornerShape(50.dp)),
                            contentScale = ContentScale.Crop



                        )
                    }
                }
            }
        }
    }
}

@Preview(showBackground = true)
@Composable

fun PreviewBoxs(){
    BoxThem()
}