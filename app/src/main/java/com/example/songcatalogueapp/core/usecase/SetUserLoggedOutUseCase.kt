package com.example.songcatalogueapp.core.usecase

import com.example.songcatalogueapp.core.repository.UserRepository

class SetUserLoggedOutUseCase(
    private val userRepository: UserRepository
) {
    suspend operator fun invoke() {
        userRepository.setUserLoggedOut()
    }
}