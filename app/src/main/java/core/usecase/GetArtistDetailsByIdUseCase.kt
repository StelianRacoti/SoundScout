package core.usecase

import core.model.ArtistDetails
import core.repository.ArtistDetailsRepository
import kotlinx.coroutines.flow.Flow

class GetArtistDetailsByIdUseCase(
    private val artistDetailsRepository: ArtistDetailsRepository
) {
    operator fun invoke(songId: Int): Flow<ArtistDetails?> {
        return artistDetailsRepository.findArtistDetailsById(songId)
    }
}