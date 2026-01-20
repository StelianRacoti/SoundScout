package com.example.songcatalogueapp.core.model

import java.time.LocalDate

data class SongDetails(
    val id: Int = 0,                     // matches the Song id
    val duration: Int = 0,               // in seconds
    val bpm: Int = 0,
    val featuredArtists: List<String> = emptyList<String>(),
    val musicVideo: Boolean = false,
    val noStreams: Int = 0,
    val releaseDate: LocalDate = LocalDate.MIN,
    val artistID: Int = 0,
    val artistName: String = "",
    val videoID: String = "",
    val lyrics: String = "",
    val genres: List<Genre> = emptyList()

)