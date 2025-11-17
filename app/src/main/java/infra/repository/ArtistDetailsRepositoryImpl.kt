package infra.repository

import core.model.ArtistDetails
import core.repository.ArtistDetailsRepository
import infra.datasources.ArtistsDetailsDataSource

class ArtistDetailsRepositoryImpl(
    private val artistsDetailsDataSource: ArtistsDetailsDataSource
) :
    ArtistDetailsRepository {
    override val artistDetailsList: List<ArtistDetails>
        get() = artistsDetailsDataSource.artistDetailsList

    override fun findArtistDetailsById(songId: Int): ArtistDetails? {
        return artistDetailsList.find { it.id == songId }
    }
}