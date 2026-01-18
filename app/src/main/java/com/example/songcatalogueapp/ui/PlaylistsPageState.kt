package com.example.songcatalogueapp.ui

import com.example.myfirstproject.project.Song
import com.example.songcatalogueapp.core.model.Playlist

data class PlaylistsPageState(
    val playlistsList: List<Playlist> = emptyList(),
    val selectedPlaylistSongs: List<Song> = emptyList(),
    val selectedPLaylist: Playlist? = null,
    val favouriteSongs: List<Int> = emptyList()
)
