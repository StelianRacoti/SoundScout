package com.example.songcatalogueapp.core.usecase

import com.example.songcatalogueapp.core.model.SongDetails
import com.example.songcatalogueapp.core.repository.SongDetailsRepository
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class GetSongDetailsByIdUseCase @Inject constructor(
    private val songDetailsRepository: SongDetailsRepository
) {

    operator fun invoke(songId: Int): Flow<SongDetails?> {
        return songDetailsRepository.findSongDetailById(songId)
    }
}