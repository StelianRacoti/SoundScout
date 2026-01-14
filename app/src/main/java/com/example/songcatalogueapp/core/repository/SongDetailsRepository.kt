package com.example.songcatalogueapp.core.repository

import com.example.songcatalogueapp.core.model.SongDetails
import kotlinx.coroutines.flow.Flow

interface SongDetailsRepository {
    fun findSongDetailById(songId: Int): Flow<SongDetails?>

    val songs: Flow<List<SongDetails>>
}