package com.example.myfirstproject.project

class SongRepoImplementation : SongRepository {
    var songCatalogue = mutableListOf<Song>()
    override fun getAllSongs(): List<Song> {
        return songCatalogue.toList()
    }
}