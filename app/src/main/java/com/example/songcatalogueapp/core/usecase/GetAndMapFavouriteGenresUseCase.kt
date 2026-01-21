package com.example.songcatalogueapp.core.usecase

import com.example.songcatalogueapp.core.model.Genre
import com.example.songcatalogueapp.core.repository.UserRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import javax.inject.Inject

class GetAndMapFavouriteGenresUseCase @Inject constructor(
    private val userRepository: UserRepository
) {

    operator fun invoke(): Flow<List<Genre>> =
        userRepository.getSelectedGenres()
            .map { ids ->
                ids.mapNotNull { Genre.entries.getOrNull(it) }
            }
}
