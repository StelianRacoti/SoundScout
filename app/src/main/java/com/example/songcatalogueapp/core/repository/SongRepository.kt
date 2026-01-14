package com.example.songcatalogueapp.core.repository

import com.example.myfirstproject.project.Song
import kotlinx.coroutines.flow.Flow

interface SongRepository {
    fun searchSongs(query: String): Flow<List<Song>>
    val songs: Flow<List<Song>>

    fun findSongById(id: Int): Flow<Song>
}



