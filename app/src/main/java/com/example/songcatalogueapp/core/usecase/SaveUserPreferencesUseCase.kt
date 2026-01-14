package com.example.songcatalogueapp.core.usecase

import com.example.songcatalogueapp.core.repository.UserRepository
import javax.inject.Inject

class SaveUserPreferencesUseCase @Inject constructor(
    private val userRepository: UserRepository
) {

    suspend operator fun invoke(genres: List<Int>, artists: List<Int>) {
        userRepository.saveSelectedGenres(genres)
        userRepository.saveSelectedArtists(artists)
        userRepository.saveRememberLoggedIn(isLoggedIn = true)
        return
    }

}