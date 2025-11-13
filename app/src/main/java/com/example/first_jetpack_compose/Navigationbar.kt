package com.example.first_jetpack_compose

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.filled.Share
import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController

@Composable
fun MyNavigationBar(modifier: Modifier = Modifier) {
    val controller = rememberNavController()
    Scaffold(
        bottomBar = {
            NavigationBar {
                NavigationBarItem(
                    selected = true,
                    onClick = {controller.navigate("Share")},
                    icon = { Icon(Icons.Default.Share, contentDescription = null) },
                    label = { Text("Share") }
                )
                NavigationBarItem(
                    selected = false,
                    onClick = {controller.navigate("Person")},
                    icon = { Icon(Icons.Default.Person, contentDescription = null) },
                    label = { Text("Person") }
                )
                NavigationBarItem(
                    selected = false,
                    onClick = {controller.navigate("Search")},
                    icon = { Icon(Icons.Default.Search, contentDescription = null) },
                    label = { Text("Search") }
                )
                NavigationBarItem(
                    selected = false,
                    onClick = {controller.navigate("Favorite")},
                    icon = { Icon(Icons.Default.Favorite, contentDescription = null) },
                    label = { Text("Favorite") }
                )
            }
        }
    ) { item ->
        NavHost(navController = controller, startDestination = "null", modifier.padding(item)) {
          composable("Shopping"){
          ShoppingScreen()
          }
            composable("Person"){
          PersonScreen()
            }
            composable("Search"){
          SearchScreen()
            }
            composable("Favorite"){
          FavoriteScreen()
            }
        }
    }
}

@Composable
fun ShoppingScreen(modifier: Modifier = Modifier){
    Box(modifier.fillMaxSize(),
        contentAlignment = Alignment.Center
        ){
        Image(painter = painterResource(id = R.drawable.myimage1),
            contentDescription = null,
            contentScale = ContentScale.Crop
            )
    }
}


@Composable
fun PersonScreen(modifier: Modifier = Modifier){
    Box(modifier.fillMaxSize(),
        contentAlignment = Alignment.Center
    ){
        Image(painter = painterResource(id = R.drawable.myimage2),
            contentDescription = null,
            contentScale = ContentScale.Crop
        )
    }
}


@Composable
fun SearchScreen(modifier: Modifier = Modifier){
    Box(modifier.fillMaxSize(),
        contentAlignment = Alignment.Center
    ){
        Image(painter = painterResource(id = R.drawable.myimage3),
            contentDescription = null,
            contentScale = ContentScale.Crop
        )
    }
}


@Composable
fun FavoriteScreen(modifier: Modifier = Modifier){
    Box(modifier.fillMaxSize(),
        contentAlignment = Alignment.Center
    ){
        Image(painter = painterResource(id = R.drawable.myimage4),
            contentDescription = null,
            contentScale = ContentScale.Crop
        )
    }
}



