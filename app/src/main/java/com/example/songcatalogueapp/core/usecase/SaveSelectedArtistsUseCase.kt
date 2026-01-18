package com.example.songcatalogueapp.core.usecase

import com.example.songcatalogueapp.core.repository.UserRepository
import javax.inject.Inject

class SaveSelectedArtistsUseCase @Inject constructor(
    private val userRepository: UserRepository
) {

    suspend operator fun invoke(artists: List<Int>) {
        userRepository.saveSelectedArtists(artists)
        //return
    }
}