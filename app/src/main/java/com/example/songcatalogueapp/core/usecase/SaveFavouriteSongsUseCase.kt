package com.example.songcatalogueapp.core.usecase

import com.example.songcatalogueapp.core.repository.UserRepository
import javax.inject.Inject

class SaveFavouriteSongsUseCase @Inject constructor(
    private val userRepository: UserRepository
) {

    suspend operator fun invoke(songsIds: List<Int>) {
        userRepository.saveFavouriteSongs(songsIds = songsIds)
        return
    }
}