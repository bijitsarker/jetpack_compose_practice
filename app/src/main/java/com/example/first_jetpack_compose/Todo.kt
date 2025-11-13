package com.example.first_jetpack_compose

import android.icu.text.SimpleDateFormat
import android.os.Build
import androidx.annotation.RequiresApi
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeContentPadding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.Button
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import java.time.Instant
import java.util.Date
import java.util.Locale

data class Todo(
    var id: Int,
    var title: String,
    var createdAt: Date
)

@RequiresApi(Build.VERSION_CODES.O)
fun fakeTodo(): List<Todo>{
   return listOf(
       Todo(1,"First Todo",Date.from(Instant.now())),
       Todo(2,"My Second Todo", Date.from(Instant.now())),
       Todo(3,"This is my third Todo", Date.from(Instant.now())),
       Todo(4,"This will be my fourth Todo so i can use it in create Ui", Date.from(Instant.now()))
   )
}

@RequiresApi(Build.VERSION_CODES.O)
@Composable
fun MainTodoList() {
    val todoList = fakeTodo()
    var field by remember{ mutableStateOf("") }
    Column(
        modifier = Modifier.fillMaxSize()
            .safeContentPadding()
            .padding(horizontal = 8.dp, vertical = 4.dp)
    ){
      Row(modifier = Modifier.fillMaxWidth()
          .padding(8.dp),
          horizontalArrangement = Arrangement.SpaceEvenly
      ){
          OutlinedTextField(value = field,
              onValueChange = {field = it},
              label = {Text("Search...")},
              leadingIcon = {Icon(
                  Icons.Default.Search,
                  contentDescription = "Search",
                  tint =Color.Black
              )
              }
          )
          Button(onClick = {}) { Text("Add")}
      }

        LazyColumn(modifier = Modifier
            .fillMaxSize(),
            contentPadding = PaddingValues(8.dp)
        ) {
            itemsIndexed(todoList){index, item ->
                TodoItem(item)
            }
        }
    }
}

@Composable
fun TodoItem(item: Todo){
    Row (
        modifier = Modifier.fillMaxWidth()
            .padding(8.dp)
            .clip(shape = RoundedCornerShape(16.dp))
            .background(MaterialTheme.colorScheme.primary)
            .padding(16.dp)
    ){
        Column(modifier = Modifier.weight(1f)) {
            Text(text = SimpleDateFormat("HH:mm:aa, dd/mm", Locale.ENGLISH).format(item.createdAt),
                fontSize = 12.sp,
                color = Color.LightGray
                )
            Text(item.title,
                fontSize = 20.sp,
                color = Color.White
                )
        }
        IconButton(onClick = {}) {
            Icon(painter = painterResource(id = R.drawable.baseline_delete_24),
                contentDescription = "Delete",
                tint = Color.White
            )
        }
    }
}