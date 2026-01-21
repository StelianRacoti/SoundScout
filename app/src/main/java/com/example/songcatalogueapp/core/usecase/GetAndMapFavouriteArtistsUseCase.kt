package com.example.songcatalogueapp.core.usecase

import com.example.songcatalogueapp.core.model.ArtistDetails
import com.example.songcatalogueapp.core.repository.ArtistDetailsRepository
import com.example.songcatalogueapp.core.repository.UserRepository
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.flatMapLatest
import kotlinx.coroutines.flow.flowOf
import javax.inject.Inject

class GetAndMapFavouriteArtistsUseCase @Inject constructor(
    private val userRepository: UserRepository,
    private val artistDetailsRepository: ArtistDetailsRepository
) {

    @OptIn(ExperimentalCoroutinesApi::class)
    operator fun invoke(): Flow<List<ArtistDetails>> =
        userRepository.getSelectedArtists()
            .flatMapLatest { artistIds ->
                if (artistIds.isEmpty()) {
                    flowOf(emptyList())
                } else {
                    combine(
                        artistIds.map { id ->
                            artistDetailsRepository.findArtistDetailsById(id)
                        }
                    ) { artists ->
                        artists.filterNotNull()
                    }
                }
            }
}