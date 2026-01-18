package com.example.songcatalogueapp.core.repository

import com.example.songcatalogueapp.core.model.User
import kotlinx.coroutines.flow.Flow
import javax.annotation.meta.TypeQualifierNickname

interface UserRepository {
    fun checkUserLoggedIn(): Flow<Boolean>
    suspend fun setUserLoggedOut()
    fun getSavedUser(): Flow<User>
    fun getSelectedArtists(): Flow<List<Int>>
    fun getSelectedGenres(): Flow<List<Int>>
    fun loginUser(email: String, password: String, isLoggedIn: Boolean): Flow<Boolean>
    suspend fun registerUser(email: String, name: String, nickname: String,  password: String)

    suspend fun saveSelectedGenres(genres: List<Int>)
    suspend fun saveSelectedArtists(artistIDs: List<Int>)

    suspend fun saveRememberLoggedIn(isLoggedIn: Boolean)
    suspend fun saveProfileImage(uriString: String)
    fun getProfileImage(): Flow<String?>
    suspend fun saveFavouriteSongs(songsIds: List<Int>)
    fun getFavouriteSongs(): Flow<List<Int>?>

}