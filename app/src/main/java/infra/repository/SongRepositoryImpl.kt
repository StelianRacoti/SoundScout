package com.example.myfirstproject.project

import core.repository.SongRepository
import infra.datasources.SongsDataSource
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow

class SongRepositoryImpl(
    private val songsDataSource: SongsDataSource
) : SongRepository {

    override val songs: Flow<List<Song>> = flow {
        delay(2_000)
        emit(songsDataSource.songs)
    }

}
