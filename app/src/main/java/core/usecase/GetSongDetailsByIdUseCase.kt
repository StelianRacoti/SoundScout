package core.usecase

import core.model.SongDetails
import core.repository.SongDetailsRepository

class GetSongDetailsByIdUseCase (
    private val songDetailsRepository: SongDetailsRepository
) {
    operator fun invoke(songId: Int): SongDetails? {
        return songDetailsRepository.findSongDetailById(songId)
    }
}