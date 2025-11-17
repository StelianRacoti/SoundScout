package core.usecase

import com.example.myfirstproject.project.Song
import core.repository.SongRepository

class GetAllSongsUseCase(
    private val songRepository: SongRepository
) {
    operator fun invoke(): List<Song> {
        return songRepository.songs
    }
}