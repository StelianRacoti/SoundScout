package com.example.songcatalogueapp.core.usecase

import com.example.myfirstproject.project.Song
import com.example.songcatalogueapp.core.repository.SongRepository
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class GetAllSongsUseCase @Inject constructor(
    private val songRepository: SongRepository
) {

    operator fun invoke(): Flow<List<Song>> {
        return songRepository.songs
    }
}