package com.example.screenapp

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedCard
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.contentColorFor
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.text.style.LineHeightStyle
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.window.Dialog
import androidx.compose.ui.window.DialogProperties

@Preview


@Composable
fun OpenLazyColumn(){
    var open by remember{mutableStateOf(false)}
    Column(Modifier.fillMaxSize(),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
        ) {
        Button(onClick = { open = true }) { Text("Open") }
    }
    if (open){
        Dialog(onDismissRequest = {open = false},
            properties = DialogProperties(usePlatformDefaultWidth = false)  // Dialog full screen
            ) {
            Box(Modifier.fillMaxSize(),
              contentAlignment =Alignment.Center
                ){
                LazyColumnDemo()
            }
        }
    }
}



@Composable
fun LazyColumnDemo(){
    val list = listOf("Apple", "Banana", "Mango", "Orange", "Grapes",
        "Pineapple", "Lemon", "Watermelon", "Papaya", "Guava",
        "Strawberry", "Blueberry", "Kiwi", "Peach", "Cherry",
        "Pear", "Plum", "Apricot", "Coconut", "Fig",
        "Pomegranate", "Lychee", "Dragon Fruit", "Passion Fruit", "Raspberry",
        "Blackberry", "Tangerine", "Mulberry", "Cantaloupe", "Honeydew",
        "Cranberry", "Jackfruit", "Date", "Starfruit", "Durian",
        "Avocado", "Nectarine", "Custard Apple", "Persimmon", "Gooseberry",
        "Sapodilla", "Jujube", "Rambutan", "Mangosteen", "Longan",
        "Tamarind", "Olive", "Soursop", "Carambola", "Breadfruit")

  Column (Modifier
      .fillMaxSize()
      .padding(10.dp)
      .background(Color.Black)
  ){
     LazyColumn( modifier = Modifier
         .fillMaxSize()
         .background(Color.Black),
       contentPadding = PaddingValues(16.dp),

       verticalArrangement = Arrangement.spacedBy(8.dp)
   ) {
         itemsIndexed(list) { index, item ->
             Text(
                 text = "\uD83C\uDF4E Fruit: $item ",
                 modifier = Modifier
                     .fillMaxWidth()
                     .background(Color(0xFFE0E0E0))
                     .padding(16.dp)
             )

             if ((index + 1) % 5 == 0) {
                 AddSection("\uD83C\uDFA8Special Offer #${(index + 1) / 5}\uD83C\uDFA8\uD83C\uDF53")
             }
         }
     }
   }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AddSection(title: String, icon: ImageVector =  Icons.Default.Favorite, ) {
    var showAdd by remember { mutableStateOf(false) }
    Card(
        Modifier
            .fillMaxWidth()
            .padding(vertical = 4.dp),
        colors = CardDefaults.cardColors(
            containerColor = Color(0xFFBBDEFB)
        ),
        shape = RoundedCornerShape(20.dp),
        elevation = CardDefaults.cardElevation(4.dp)
    ) {
        Column(
            Modifier
                .padding(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(
                text = title,
                style = MaterialTheme.typography.titleMedium,
                color = Color.DarkGray
            )
            Spacer(Modifier.height(10.dp))
            Row(verticalAlignment = Alignment.CenterVertically) {
                Button(onClick = { showAdd = !showAdd }) {
                    Icon(Icons.Default.Add, contentDescription = null)
                    Spacer(Modifier.width(8.dp))
                    Text(
                        text = "View Add"
                    )
                }
                Spacer(Modifier.width(50.dp))
                Text(
                    text = "Offer Offer Offer \uD83D\uDC4F",
                    style = MaterialTheme.typography.titleMedium,
                    color = Color.DarkGray,
                    fontSize = 16.sp,
                    //textAlign = TextAlign.End
                )
    if (showAdd) {
                    if (showAdd) {
                        AlertDialog(
                            onDismissRequest = {
                                showAdd = false
                            },
                            title = {
                                Text("\uD83C\uDF81  Special Offer")
                            },
                            text = {
                                Column {
                                    Text("Buy 2 fruits and get 1 free! \uD83C\uDF4E\uD83C\uDF4C\uD83C\uDF4D")
                                    Spacer(Modifier.height(8.dp))
                                    Text("Valid until: 30th November 2025")
                                    Spacer(Modifier.height(8.dp))
                                    Text("Use Code: FRUITFEST2025")
                                }
                            },


                            confirmButton = {
                                TextButton(onClick = {if (showAdd) "Order Confirm Now" else null}){
                                    Text("Confirm")
                                }
                            },
                            dismissButton = {TextButton(onClick = {showAdd = false}) {
                                Text("Cancel")
                            }
                            },
                            containerColor = Color(0xFFFFF59D),
                            titleContentColor = Color.DarkGray,
                            textContentColor = Color.Black

                        )

                    }
                }
            }
        }
    }
}
