package com.example.songcatalogueapp.core.usecase

import com.example.songcatalogueapp.core.model.User
import com.example.songcatalogueapp.core.repository.UserRepository
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class GetSavedUserDataUseCase @Inject constructor(
    private val userRepository: UserRepository
) {

    operator fun invoke(): Flow<User> {
        return userRepository.getSavedUser()
    }
}