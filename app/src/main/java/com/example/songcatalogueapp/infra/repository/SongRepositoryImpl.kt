package com.example.myfirstproject.project

import com.example.songcatalogueapp.core.repository.SongRepository
import com.example.songcatalogueapp.infra.datasources.SongsDataSource
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.flow.map
import javax.inject.Inject

class SongRepositoryImpl @Inject constructor(
    private val songsDataSource: SongsDataSource
) : SongRepository {

    override fun searchSongs(query: String): Flow<List<Song>> {
        return songs.map { list ->
            if (query.isBlank()) {
                emptyList() // return empty list when query is blank
            } else {
                list.filter { song ->
                    song.title.contains(query, ignoreCase = true) ||
                            song.artist.contains(query, ignoreCase = true)
                }
            }
        }
    }

    override val songs: Flow<List<Song>> = flow {
        //delay(2_000)
        emit(songsDataSource.songs)
    }

    override fun findSongById(id: Int): Flow<Song> = songs.map { songList ->
        songList.first { it.id == id }
    }

}