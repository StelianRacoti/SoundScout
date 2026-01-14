package com.example.songcatalogueapp.core.usecase

import com.example.songcatalogueapp.core.model.ArtistDetails
import com.example.songcatalogueapp.core.repository.ArtistDetailsRepository
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class GetArtistDetailsByIdUseCase @Inject constructor(
    private val artistDetailsRepository: ArtistDetailsRepository
) {

    operator fun invoke(songId: Int): Flow<ArtistDetails?> {
        return artistDetailsRepository.findArtistDetailsById(songId)
    }
}