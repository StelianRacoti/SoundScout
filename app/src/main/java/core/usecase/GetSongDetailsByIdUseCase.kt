package core.usecase

import core.model.SongDetails
import core.repository.SongDetailsRepository
import kotlinx.coroutines.flow.Flow

class GetSongDetailsByIdUseCase(
    private val songDetailsRepository: SongDetailsRepository
) {
    operator fun invoke(songId: Int): Flow<SongDetails?> {
        return songDetailsRepository.findSongDetailById(songId)
    }
}