package core.repository

import core.model.User

interface UserRepository {
    fun checkUserLoggedIn(): Boolean
    fun setUserLoggedOut()
    fun getSavedUser(): User
    fun loginUser(email: String, password: String, isLoggedIn: Boolean): Boolean
    fun registerUser(email: String, password: String)

}