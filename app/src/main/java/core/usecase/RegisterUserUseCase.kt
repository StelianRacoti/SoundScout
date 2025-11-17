package core.usecase

import core.repository.UserRepository

class RegisterUserUseCase(
    private val userRepository: UserRepository
) {
    operator fun invoke(email: String, password: String) {
        return userRepository.registerUser(email, password)
    }
}