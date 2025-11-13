package core.usecase

import core.repository.UserRepository

class LoginUserUseCase(
    private val userRepository: UserRepository
) {
    operator fun invoke(email: String, password: String, isLoggedIn: Boolean): Boolean {
        return userRepository.loginUser(email, password, isLoggedIn)
    }
}