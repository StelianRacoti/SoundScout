package infra.repository

import core.model.User
import core.repository.UserRepository
import infra.local.SharedPreferencesHelper
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.flow.map

class UserRepositoryImpl(
    private val sharedPreferencesHelper: SharedPreferencesHelper
) : UserRepository {

    override fun checkUserLoggedIn(): Flow<Boolean> = getSavedUser().map { user ->
        user.isLoggedIn
    }

    override suspend fun setUserLoggedOut() {
        sharedPreferencesHelper.saveBoolean(SharedPreferencesHelper.IS_LOGGED_IN, false)
    }

    override fun getSavedUser(): Flow<User> = flow {
        val savedEmail = sharedPreferencesHelper.getString(SharedPreferencesHelper.EMAIL)
        val savedPassword = sharedPreferencesHelper.getString(SharedPreferencesHelper.PASSWORD)
        val isLoggedIn = sharedPreferencesHelper.getBoolean(SharedPreferencesHelper.IS_LOGGED_IN)
        emit(User(savedEmail, savedPassword, isLoggedIn))
    }

    override fun loginUser(email: String, password: String, isLoggedIn: Boolean): Flow<Boolean> =
        getSavedUser().map {
            (it.email == email && it.password == password).also {
                saveRememberLoggedIn(isLoggedIn)
            }
        }

    private fun saveRememberLoggedIn(rememberLoggedIn: Boolean) {
        sharedPreferencesHelper.saveBoolean(
            SharedPreferencesHelper.IS_LOGGED_IN,
            rememberLoggedIn
        )
    }

    override suspend fun registerUser(email: String, password: String) {
        sharedPreferencesHelper.saveString(SharedPreferencesHelper.EMAIL, email)
        sharedPreferencesHelper.saveString(SharedPreferencesHelper.PASSWORD, password)
    }
}