package com.example.songcatalogueapp.core.usecase

import com.example.songcatalogueapp.core.repository.UserRepository
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class LoginUserUseCase @Inject constructor(
    private val userRepository: UserRepository
) {

    operator fun invoke(email: String, password: String, isLoggedIn: Boolean): Flow<Boolean> {
        return userRepository.loginUser(email, password, isLoggedIn)
    }
}