package com.example.songcatalogueapp.core.usecase

import com.example.songcatalogueapp.core.model.ArtistDetails
import com.example.songcatalogueapp.core.repository.ArtistDetailsRepository
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class FilterArtistsByGenreUseCase @Inject constructor(
    private val artistDetailsRepository: ArtistDetailsRepository
) {

    operator fun invoke(genresOrdinals: List<Int>): Flow<List<ArtistDetails>> {
        return artistDetailsRepository.getArtistsByGenres(genresOrdinals = genresOrdinals)
    }
}