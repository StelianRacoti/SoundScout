package com.example.songcatalogueapp.ui

import com.example.myfirstproject.project.Song

data class SongListState(
    val songList: List<Song> = emptyList(),
    val isLoading: Boolean = false,
    //  search part
    val searchQuery: String = "",
    val searchResults: List<Song> = emptyList(),
    val favouriteSongs: List<Int> = emptyList()
)