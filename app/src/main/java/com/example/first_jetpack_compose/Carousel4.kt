package com.example.first_jetpack_compose


import androidx.compose.foundation.ExperimentalFoundationApi
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.pager.VerticalPager
import androidx.compose.foundation.pager.rememberPagerState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview

@OptIn(ExperimentalFoundationApi ::class)
@Preview
@Composable
fun ImageCarousel(){
    val images = listOf(
        R.drawable.my_image,
        R.drawable.my_image2,
        R.drawable.my_image3,
        R.drawable.my_image4,
        R.drawable.my_image5,
        R.drawable.my_image6,
    )
    val pagerState = rememberPagerState(pageCount = {images.size} )
    VerticalPager(state = pagerState) {page ->
        Box(modifier = Modifier
            .fillMaxSize(),

            contentAlignment = Alignment.Center
        ){
            Image(
                painter = painterResource(images[page]),
                contentDescription = null,
                contentScale = ContentScale.Crop,
                modifier = Modifier.fillMaxSize()

            )
        }
    }
}