package infra.repository

import core.model.ArtistDetails
import core.repository.ArtistDetailsRepository
import infra.datasources.ArtistsDetailsDataSource
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow

class ArtistDetailsRepositoryImpl(
    private val artistsDetailsDataSource: ArtistsDetailsDataSource
) :
    ArtistDetailsRepository {

    override fun findArtistDetailsById(songId: Int): Flow<ArtistDetails?> = flow {
        emit(artistsDetailsDataSource.artistDetailsList.find { it.id == songId })
    }
}