package com.example.myfirstproject.project

class SongRepoImplementation : SongRepository {

    private val _songs = mutableListOf<Song>()
    override val songs: List<Song>
        get() = _songs
}