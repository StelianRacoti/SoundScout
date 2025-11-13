package com.example.myfirstproject.project

import core.repository.SongRepository
import infra.datasources.SongsDataSource

class SongRepositoryImpl(
    private val songsDataSource: SongsDataSource
) : SongRepository {

    override val songs: List<Song>
        get() = songsDataSource.songs
}
