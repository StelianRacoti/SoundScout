package infra.repository

import core.model.User
import core.repository.UserRepository
import infra.local.SharedPreferencesHelper

class UserRepositoryImpl(
    private val sharedPreferencesHelper: SharedPreferencesHelper
) : UserRepository {
    override fun checkUserLoggedIn(): Boolean {
        val savedUser = getSavedUser()
        return savedUser.isLoggedIn
    }

    override fun setUserLoggedOut() {
        sharedPreferencesHelper.saveBoolean(SharedPreferencesHelper.IS_LOGGED_IN, false)
    }

    override fun getSavedUser(): User {
        val savedEmail = sharedPreferencesHelper.getString(SharedPreferencesHelper.EMAIL)
        val savedPassword = sharedPreferencesHelper.getString(SharedPreferencesHelper.PASSWORD)
        val isLoggedIn = sharedPreferencesHelper.getBoolean(SharedPreferencesHelper.IS_LOGGED_IN)
        return User(savedEmail, savedPassword, isLoggedIn)
    }

    override fun loginUser(email: String, password: String, isLoggedIn: Boolean): Boolean {
        val savedUser = getSavedUser()
        if (email == savedUser.email && password == savedUser.password) {
            sharedPreferencesHelper.saveBoolean(SharedPreferencesHelper.IS_LOGGED_IN, isLoggedIn)
            return true
        }
        return false
    }

    override fun registerUser(email: String, password: String) {
        sharedPreferencesHelper.saveString(SharedPreferencesHelper.EMAIL, email)
        sharedPreferencesHelper.saveString(SharedPreferencesHelper.PASSWORD, password)
    }
}