package com.example.songcatalogueapp.core.model

data class Playlist(
    val id: Int = 0,
    val title: String = "",
    val songs: List<SongDetails> = emptyList()
)

object PlaylistIDs {
    const val FAV_ARTISTS = 1
    const val FAV_GENRES = 2
    const val DISCOVER = 3
}