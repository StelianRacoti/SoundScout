package com.example.songcatalogueapp.infra.repository

import com.example.songcatalogueapp.core.model.User
import com.example.songcatalogueapp.core.repository.UserRepository
import com.example.songcatalogueapp.infra.local.SharedPreferencesHelper
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.flow.map
import javax.inject.Inject

class UserRepositoryImpl @Inject constructor(
    private val sharedPreferencesHelper: SharedPreferencesHelper
) : UserRepository {

    override fun checkUserLoggedIn(): Flow<Boolean> = getSavedUser().map { user ->
        user.isLoggedIn
    }

    override suspend fun setUserLoggedOut() {
        sharedPreferencesHelper.saveBoolean(SharedPreferencesHelper.Companion.IS_LOGGED_IN, false)
    }

    override fun getSavedUser(): Flow<User> = flow {
        val savedEmail = sharedPreferencesHelper.getString(SharedPreferencesHelper.Companion.EMAIL)
        val savedPassword =
            sharedPreferencesHelper.getString(SharedPreferencesHelper.Companion.PASSWORD)
        val isLoggedIn =
            sharedPreferencesHelper.getBoolean(SharedPreferencesHelper.Companion.IS_LOGGED_IN)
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
            SharedPreferencesHelper.Companion.IS_LOGGED_IN,
            rememberLoggedIn
        )
    }

    override suspend fun registerUser(email: String, password: String) {
        sharedPreferencesHelper.saveString(SharedPreferencesHelper.Companion.EMAIL, email)
        sharedPreferencesHelper.saveString(SharedPreferencesHelper.Companion.PASSWORD, password)
    }
}