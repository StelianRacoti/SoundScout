package com.example.myfirstproject.project

import com.example.songcatalogueapp.core.repository.SongRepository
import com.example.songcatalogueapp.infra.datasources.SongsDataSource
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import javax.inject.Inject

class SongRepositoryImpl @Inject constructor(
    private val songsDataSource: SongsDataSource
) : SongRepository {

    override val songs: Flow<List<Song>> = flow {
        delay(2_000)
        emit(songsDataSource.songs)
    }

}
