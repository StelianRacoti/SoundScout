package core.usecase

import core.repository.UserRepository
import kotlinx.coroutines.flow.Flow

class LoginUserUseCase(
    private val userRepository: UserRepository
) {
    operator fun invoke(email: String, password: String, isLoggedIn: Boolean): Flow<Boolean> {
        return userRepository.loginUser(email, password, isLoggedIn)
    }
}