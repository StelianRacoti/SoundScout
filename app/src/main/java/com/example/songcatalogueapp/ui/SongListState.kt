package com.example.songcatalogueapp.ui

import com.example.myfirstproject.project.Song

data class SongListState(
    val isLoading: Boolean = false,
    val songList: List<Song> = emptyList(),
    val filteredSongs: List<Song> = emptyList(),
    val searchQuery: String = ""
)