package com.example.songcatalogueapp.infra.repository

import android.util.Log
import androidx.compose.animation.SharedTransitionScope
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
        val savedNickname =
            sharedPreferencesHelper.getString(SharedPreferencesHelper.Companion.NICKNAME)
        val savedName = sharedPreferencesHelper.getString(SharedPreferencesHelper.Companion.NAME)
        emit(
            User(
                email = savedEmail,
                isLoggedIn = isLoggedIn,
                password = savedPassword,
                name = savedName,
                nickname = savedNickname
            )
        )
    }

    override fun loginUser(email: String, password: String, isLoggedIn: Boolean): Flow<Boolean> =
        getSavedUser().map {
            (it.email == email && it.password == password).also {
                saveRememberLoggedIn(isLoggedIn)
            }
        }

    override suspend fun saveRememberLoggedIn(isLoggedIn: Boolean) {
        sharedPreferencesHelper.saveBoolean(
            SharedPreferencesHelper.Companion.IS_LOGGED_IN,
            isLoggedIn
        )
    }

    override suspend fun registerUser(
        email: String,
        name: String,
        nickname: String,
        password: String
    ) {
        sharedPreferencesHelper.saveString(SharedPreferencesHelper.Companion.EMAIL, email)
        sharedPreferencesHelper.saveString(SharedPreferencesHelper.Companion.PASSWORD, password)
        sharedPreferencesHelper.saveString(SharedPreferencesHelper.Companion.NAME, name)
        sharedPreferencesHelper.saveString(SharedPreferencesHelper.Companion.NICKNAME, nickname)
    }

    override suspend fun saveSelectedGenres(genres: List<Int>) {
        // Remember to make a constant for the selected Genres !!!!
        //
        //
        //
        sharedPreferencesHelper.saveIntList("selected_genres", genres)
        val genresSaved = sharedPreferencesHelper.getIntList("selected_genres")
        Log.d("Onboarding", "Genres saved in SharedPreferences: $genresSaved")
    }

    override suspend fun saveSelectedArtists(artistIDs: List<Int>) {
        sharedPreferencesHelper.saveIntList("selected_artists", artistIDs)
        val artistsSaved = sharedPreferencesHelper.getIntList("selected_artists")
        Log.d("Onboarding", "Artists saved in SharedPreferences: $artistsSaved")
    }

    override fun getSelectedArtists(): Flow<List<Int>> = flow {
        val selectedArtists = sharedPreferencesHelper.getIntList("selected_artists")
        Log.d("PLAYLIST", "Selected artists = $selectedArtists")
        emit(selectedArtists)
    }

    override fun getSelectedGenres(): Flow<List<Int>> = flow {
        val selectedGenres = sharedPreferencesHelper.getIntList("selected_genres")
        emit(selectedGenres)
    }

    override suspend fun saveProfileImage(uriString: String) {
        sharedPreferencesHelper.saveString(SharedPreferencesHelper.PROFILE_IMAGE_URI, uriString)
    }

    override fun getProfileImage(): Flow<String?> = flow {
        val profileImageUri = sharedPreferencesHelper.getString(SharedPreferencesHelper.PROFILE_IMAGE_URI)
        emit(profileImageUri)
    }

    override suspend fun saveFavouriteSongs(songsIds: List<Int>) {
        sharedPreferencesHelper.saveIntList(SharedPreferencesHelper.FAVOURITE_SONGS, songsIds)
    }

    override fun getFavouriteSongs(): Flow<List<Int>?> = flow{
        val songsIds = sharedPreferencesHelper.getIntList(SharedPreferencesHelper.FAVOURITE_SONGS)
        emit(songsIds)
    }
}