package core.usecase

import core.repository.UserRepository

class SetUserLoggedOutUseCase(
    private val userRepository: UserRepository
) {
    suspend operator fun invoke() {
        userRepository.setUserLoggedOut()
    }
}