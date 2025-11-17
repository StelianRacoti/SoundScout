package core.usecase

import core.model.ArtistDetails
import core.repository.ArtistDetailsRepository

class GetArtistDetailsByIdUseCase(
    private val artistDetailsRepository: ArtistDetailsRepository
) {
    operator fun invoke(songId: Int): ArtistDetails? {
        return artistDetailsRepository.findArtistDetailsById(songId)
    }
}