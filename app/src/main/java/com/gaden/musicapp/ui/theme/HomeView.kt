package com.gaden.musicapp.ui.theme

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.ExperimentalFoundationApi
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.material.Card
import androidx.compose.material.Text
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import com.gaden.musicapp.R

@OptIn(ExperimentalFoundationApi::class)
@Composable
fun HomeView() {
    val categories = listOf(
        "Hits",
        "Happy",
        "Workout"
    )
    val grouped = listOf(
        "New release",
        "Favorites",
        "Top rated",
    )

    LazyColumn() {
        grouped.forEach { group ->
            this@LazyColumn.stickyHeader {
                Text(
                    text = group,
                    modifier = Modifier
                        .fillMaxWidth()
                        .background(MaterialTheme.colorScheme.surface)
                        .padding(16.dp)
                )
            }
            item {
                LazyRow() {
                    items(categories) { category ->
                        BrowserItem(category, R.drawable.ic_outline_music_note_2_24)
                    }
                }
            }
        }
    }
}

@Composable
fun BrowserItem(
    category: String,
    drawable: Int
) {
    Card(
        modifier = Modifier
            .padding(horizontal = 16.dp)
            .size(200.dp),
        border = BorderStroke(
            3.dp,
            Color.Gray
        )
    ) {
        Column(
            modifier = Modifier.fillMaxWidth(),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            Text(category)
            Image(
                painter = painterResource(drawable),
                contentDescription = "Category",
                modifier = Modifier.padding(8.dp)
            )
        }
    }
}