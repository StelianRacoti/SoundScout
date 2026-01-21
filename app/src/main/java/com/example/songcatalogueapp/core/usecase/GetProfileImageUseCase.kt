package com.example.songcatalogueapp.core.usecase

import com.example.songcatalogueapp.core.repository.UserRepository
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class GetProfileImageUseCase @Inject constructor(
    private val userRepository: UserRepository
) {

    operator fun invoke(): Flow<String?> {
        return userRepository.getProfileImage()
    }
}