package core.usecase

import core.repository.UserRepository

class CheckUserLoggedInUseCase(
    private val userRepository: UserRepository
) {

    operator fun invoke(): Boolean {
        return userRepository.checkUserLoggedIn()
    }
}