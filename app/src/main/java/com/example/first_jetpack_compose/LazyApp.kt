package com.example.first_jetpack_compose

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeContentPadding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

data class Marble(
    var charName: String,
    var name: String,
    var imageRes: Int
)
fun getAllMarble(): List<Marble>{
    return listOf(
        Marble("Iron Man", "Chris Hemsworth", R.drawable.ironman),
        Marble("Captain America", "Chris Evans", R.drawable.captain),
        Marble("Spider Man", "Tom Holland", R.drawable.spiderman),
        Marble("Doctor Strange", "Benedict Cumberbatch", R.drawable.doktor),
        Marble("Black Panther", "Chadwick Boseman", R.drawable.blackpenther),
        Marble("Ant Man", "Paul Rudd", R.drawable.antman),
        Marble("Iron Man", "Chris Hemsworth", R.drawable.ironman),
        Marble("Captain America", "Chris Evans", R.drawable.captain),
        Marble("Spider Man", "Tom Holland", R.drawable.spiderman),
        Marble("Doctor Strange", "Benedict Cumberbatch", R.drawable.doktor),
        Marble("Black Panther", "Chadwick Boseman", R.drawable.blackpenther),
        Marble("Ant Man", "Paul Rudd", R.drawable.antman),
        Marble("Iron Man", "Chris Hemsworth", R.drawable.ironman),
        Marble("Captain America", "Chris Evans", R.drawable.captain),
        Marble("Spider Man", "Tom Holland", R.drawable.spiderman),
        Marble("Doctor Strange", "Benedict Cumberbatch", R.drawable.doktor),
        Marble("Black Panther", "Chadwick Boseman", R.drawable.blackpenther),
        Marble("Ant Man", "Paul Rudd", R.drawable.antman),
        Marble("Iron Man", "Chris Hemsworth", R.drawable.ironman),
        Marble("Captain America", "Chris Evans", R.drawable.captain),
        Marble("Spider Man", "Tom Holland", R.drawable.spiderman),
        Marble("Doctor Strange", "Benedict Cumberbatch", R.drawable.doktor),
        Marble("Black Panther", "Chadwick Boseman", R.drawable.blackpenther),
        Marble("Ant Man", "Paul Rudd", R.drawable.antman),
        Marble("Iron Man", "Chris Hemsworth", R.drawable.ironman),
        Marble("Captain America", "Chris Evans", R.drawable.captain),
        Marble("Spider Man", "Tom Holland", R.drawable.spiderman),
        Marble("Doctor Strange", "Benedict Cumberbatch", R.drawable.doktor),
        Marble("Black Panther", "Chadwick Boseman", R.drawable.blackpenther),
        Marble("Ant Man", "Paul Rudd", R.drawable.antman),
        Marble("Iron Man", "Chris Hemsworth", R.drawable.ironman),
        Marble("Captain America", "Chris Evans", R.drawable.captain),
        Marble("Spider Man", "Tom Holland", R.drawable.spiderman),
        Marble("Doctor Strange", "Benedict Cumberbatch", R.drawable.doktor),
        Marble("Black Panther", "Chadwick Boseman", R.drawable.captain),
        Marble("Ant Man", "Paul Rudd", R.drawable.antman),
        Marble("Iron Man", "Chris Hemsworth", R.drawable.ironman),
        Marble("Captain America", "Chris Evans", R.drawable.captain),
        Marble("Spider Man", "Tom Holland", R.drawable.spiderman),
        Marble("Doctor Strange", "Benedict Cumberbatch", R.drawable.doktor),
        Marble("Black Panther", "Chadwick Boseman", R.drawable.blackpenther),
        Marble("Ant Man", "Paul Rudd", R.drawable.antman),
        Marble("Iron Man", "Chris Hemsworth", R.drawable.ironman),
        Marble("Captain America", "Chris Evans", R.drawable.captain),
        Marble("Spider Man", "Tom Holland", R.drawable.spiderman),
        Marble("Doctor Strange", "Benedict Cumberbatch", R.drawable.doktor),
        Marble("Black Panther", "Chadwick Boseman", R.drawable.blackpenther),
        Marble("Ant Man", "Paul Rudd", R.drawable.antman),

        )
}


@Composable
fun LazyApp(){
    var image = getAllMarble()

        LazyColumn(modifier = Modifier
            .fillMaxSize()
            .safeContentPadding(), //under space
            contentPadding = PaddingValues(8.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
            ){
            itemsIndexed(image){index, item ->
               MarbleItem(item = item)
            }
        }
    }


@Composable
fun MarbleItem(item: Marble) {
    Row(
        Modifier.fillMaxWidth()
            .padding(16.dp)
    ) {
        Image(
            painter = painterResource(id = item.imageRes),
            contentDescription = item.name,
            modifier = Modifier.clip(shape = CircleShape)
                .size(80.dp), contentScale = ContentScale.Crop
        )

        Column(
            modifier = Modifier.fillMaxWidth()
                .padding(8.dp),
            horizontalAlignment = Alignment.Start

        ) {
            Text(
                text = item.charName,
                fontSize = 22.sp,
                fontWeight = FontWeight.Bold
            )

            Text(
                text = item.name,
                fontSize = 18.sp,
                fontWeight = FontWeight.Bold
            )
        }
    }
}