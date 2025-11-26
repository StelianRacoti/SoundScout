package infra.repository

import core.model.SongDetails
import core.repository.SongDetailsRepository
import infra.datasources.SongsDetailsDataSource
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow

class SongDetailsRepositoryImpl(
    private val songDetailsDataSource: SongsDetailsDataSource
) : SongDetailsRepository {

    override fun findSongDetailById(songId: Int): Flow<SongDetails?> = flow {
        emit(songDetailsDataSource.songsDetailsList.find { it.id == songId })
    }
}