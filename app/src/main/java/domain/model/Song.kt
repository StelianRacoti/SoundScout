package com.example.myfirstproject.project

import domain.model.Genre
// Song class
data class Song(
    val id: Int,
    val title: String,
    val artist: String,
    val genres: List<Genre>
)
