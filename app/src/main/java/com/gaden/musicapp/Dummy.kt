package com.gaden.musicapp

import androidx.annotation.DrawableRes

data class DummyLib(
    @DrawableRes val icon: Int,
    val name: String
)

val libraries = listOf(
    DummyLib(R.drawable.ic_outline_music_note_2_24, "Playlist"),
    DummyLib(R.drawable.ic_outline_music_note_2_24, "Artist"),
    DummyLib(R.drawable.ic_outline_music_note_2_24, "Songs"),
    DummyLib(R.drawable.ic_outline_music_note_2_24, "Genre"),
)