package com.example.songcatalogueapp.infra.repository

import com.example.myfirstproject.project.Song
import com.example.songcatalogueapp.core.model.SongDetails
import com.example.songcatalogueapp.core.repository.SongDetailsRepository
import com.example.songcatalogueapp.infra.datasources.SongsDetailsDataSource
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import javax.inject.Inject

class SongDetailsRepositoryImpl @Inject constructor(
    private val songDetailsDataSource: SongsDetailsDataSource
) : SongDetailsRepository {

    override fun findSongDetailById(songId: Int): Flow<SongDetails?> = flow {
        emit(songDetailsDataSource.songsDetailsList.find { it.id == songId })
    }

    override val songs: Flow<List<SongDetails>> = flow {
        //delay(2_000)
        emit(songDetailsDataSource.songsDetailsList)
    }
}