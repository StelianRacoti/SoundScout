package com.example.songcatalogueapp.core.repository

import com.example.songcatalogueapp.core.model.User
import kotlinx.coroutines.flow.Flow

interface UserRepository {
    fun checkUserLoggedIn(): Flow<Boolean>
    suspend fun setUserLoggedOut()
    fun getSavedUser(): Flow<User>
    fun loginUser(email: String, password: String, isLoggedIn: Boolean): Flow<Boolean>
    suspend fun registerUser(email: String, password: String)

}