package com.example.myfirstproject.project

interface SongRepository {
    private val songs: List<Song>
        get() = songs
    fun getAllSongs(): List<Song>
}