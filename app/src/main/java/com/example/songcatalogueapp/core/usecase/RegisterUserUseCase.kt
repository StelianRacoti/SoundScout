package com.example.songcatalogueapp.core.usecase

import com.example.songcatalogueapp.core.repository.UserRepository
import javax.inject.Inject

class RegisterUserUseCase @Inject constructor(
    private val userRepository: UserRepository
) {

    suspend operator fun invoke(
        email: String,
        password: String,
        nickname: String,
        name: String
    ) {

        return userRepository.registerUser(
            email = email,
            password = password,
            nickname = nickname,
            name = name
        )
    }
}