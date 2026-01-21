package com.example.songcatalogueapp.core.usecase

import android.net.Uri
import com.example.songcatalogueapp.core.repository.UserRepository
import javax.inject.Inject

class UpdateProfileImageUseCase @Inject constructor(
    private val userRepository: UserRepository
) {

    suspend operator fun invoke(uri: Uri?) {
        userRepository.saveProfileImage(uri.toString())
    }
}