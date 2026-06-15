package com.example.musicappui

import androidx.annotation.DrawableRes

data class Lib(@DrawableRes val icon: Int, val name: String)

val libraries = listOf<Lib>(
    Lib(R.drawable.outline_library_music_24, name = "Playlist"),
    Lib(R.drawable.outline_library_music_24, name = "Artists"),
    Lib(R.drawable.outline_library_music_24, name = "Album"), Lib(
        R.drawable.outline_library_music_24, name = "Songs"
    ), Lib(R.drawable.outline_library_music_24, name = "Genre")
)