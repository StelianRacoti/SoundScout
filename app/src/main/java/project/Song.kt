package com.example.myfirstproject.project

import java.time.LocalDate

// Song class
data class Song(
    val title: String,
    val artist: String,
    val duration: Int,
    val bpm: Int,
    val featuredArtists: List<String>,
    val genres: List<Genre>,
    var musicVideo: Boolean,
    var noStreams: Int,
    val releaseDate: LocalDate
)



