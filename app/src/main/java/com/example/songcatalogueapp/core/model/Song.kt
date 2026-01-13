package com.example.myfirstproject.project

import com.example.songcatalogueapp.core.model.Genre

// Song class
data class Song(
    val id: Int = 0,
    val title: String = "",
    val artist: String = "",
    val genres: List<Genre> = emptyList()
)
