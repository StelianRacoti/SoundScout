package com.example.songcatalogueapp.ui.viewmodel

import android.net.Uri
import androidx.core.net.toUri
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.songcatalogueapp.core.usecase.GetAndMapFavouriteArtistsUseCase
import com.example.songcatalogueapp.core.usecase.GetAndMapFavouriteGenresUseCase
import com.example.songcatalogueapp.core.usecase.GetProfileImageUseCase
import com.example.songcatalogueapp.core.usecase.GetSavedUserDataUseCase
import com.example.songcatalogueapp.core.usecase.SetUserLoggedOutUseCase
import com.example.songcatalogueapp.core.usecase.UpdateProfileImageUseCase
import com.example.songcatalogueapp.ui.ProfilePageState
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharedFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class ProfilePageViewModel @Inject constructor(
    private val getSavedUserDataUseCase: GetSavedUserDataUseCase,
    private val getAndMapFavouriteArtistsUseCase: GetAndMapFavouriteArtistsUseCase,
    private val getAndMapFavouriteGenresUseCase: GetAndMapFavouriteGenresUseCase,
    private val loggedOutUseCase: SetUserLoggedOutUseCase,
    private val updateProfileImageUseCase: UpdateProfileImageUseCase,
    private val getProfileImageUseCase: GetProfileImageUseCase
) : ViewModel() {

    private val _state = MutableStateFlow(ProfilePageState())
    val state: StateFlow<ProfilePageState> = _state

    init {
        observeUser()
    }

    private fun observeUser() {
        viewModelScope.launch {
            getSavedUserDataUseCase().collect { user ->
                _state.update {
                    it.copy(
                        name = user.name,
                        nickname = user.nickname
                    )
                }
            }

            getAndMapFavouriteGenresUseCase().collect { genres ->

                _state.update {
                    it.copy(
                        favouriteGenres = genres
                    )
                }

            }

            getAndMapFavouriteArtistsUseCase().collect { artists ->

                _state.update {
                    it.copy(
                        favouriteArtists = artists
                    )
                }

            }

            getProfileImageUseCase().collect { uriString ->
                _state.update { current ->
                    current.copy(profileImageUri = uriString?.toUri())
                }
            }

        }
    }

    private val _setUserLoggedOutState = MutableSharedFlow<Unit>()
    val setUserLoggedOutState: SharedFlow<Unit> = _setUserLoggedOutState

    fun setUserLoggedOut() {

        viewModelScope.launch {
            _setUserLoggedOutState.emit(loggedOutUseCase.invoke())
        }
    }

    fun onProfileImageSelected(uri: Uri?) {
        viewModelScope.launch {
            updateProfileImageUseCase(uri)
            _state.update { current ->
                current.copy(profileImageUri = uri)
            }
        }
    }


}