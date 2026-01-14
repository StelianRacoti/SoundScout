package com.example.songcatalogueapp.core.repository

import com.example.myfirstproject.project.Song
import com.example.songcatalogueapp.core.model.Playlist
import com.example.songcatalogueapp.core.model.SongDetails
import kotlinx.coroutines.flow.Flow

interface PlaylistRepository {
    fun getGeneratedPlaylists(): Flow<List<Playlist>>

    fun getPlaylistById(id: Int): Flow<Playlist?>

    fun mapSongDetailsToSong(songDetails: List<SongDetails>): Flow<List<Song>>
}