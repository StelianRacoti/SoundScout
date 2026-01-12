package com.example.songcatalogueapp.core.repository

import com.example.myfirstproject.project.Song
import kotlinx.coroutines.flow.Flow

interface SongRepository {
    fun searchSongs(query: String): kotlinx.coroutines.flow.Flow<kotlin.collections.List<com.example.myfirstproject.project.Song>>

    val songs: Flow<List<Song>>
}



