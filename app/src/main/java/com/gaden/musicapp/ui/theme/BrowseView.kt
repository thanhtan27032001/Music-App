package com.gaden.musicapp.ui.theme

import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import com.gaden.musicapp.R

@Composable
fun BrowseView() {
    val categories = listOf(
        "Hits",
        "Happy",
        "Workout"
    )

    LazyVerticalGrid(
        modifier = Modifier.fillMaxSize(),
        columns = GridCells.Fixed(2)
    ) {
        items(categories) { category ->
            BrowserItem(category, R.drawable.ic_outline_music_note_2_24)
        }
    }
}