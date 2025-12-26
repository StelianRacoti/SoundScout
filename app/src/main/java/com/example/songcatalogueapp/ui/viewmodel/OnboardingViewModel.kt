package com.example.songcatalogueapp.ui.viewmodel

import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.songcatalogueapp.core.usecase.FilterArtistsByGenreUseCase
import com.example.songcatalogueapp.core.usecase.FilterArtistsByNameUseCase
import com.example.songcatalogueapp.core.usecase.GetAllArtistsUseCase
import com.example.songcatalogueapp.core.usecase.SaveUserPreferencesUseCase
import com.example.songcatalogueapp.infra.local.SharedPreferencesHelper
import com.example.songcatalogueapp.ui.OnboardingState
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class OnboardingViewModel @Inject constructor(
    private val getAllArtistsUseCase: GetAllArtistsUseCase,
    private val filterArtistsByNameUseCase: FilterArtistsByNameUseCase,
    private val filterArtistsByGenreUseCase: FilterArtistsByGenreUseCase,
    private val saveUserPreferencesUseCase: SaveUserPreferencesUseCase,
    private val sharedPreferencesHelper: SharedPreferencesHelper
) : ViewModel() {
    private val _state = MutableStateFlow(OnboardingState())
    val state: StateFlow<OnboardingState>
        get() = _state

    fun getAllArtists() {
        viewModelScope.launch {
            getAllArtistsUseCase().collect { artists ->
                _state.update {
                    it.copy(
                        artists = artists,
                        filteredArtists = artists // initial state
                    )
                }
            }
        }
    }

    fun getArtistsByName(query: String) {
        viewModelScope.launch {
            filterArtistsByNameUseCase.invoke(query = query).collect { filteredArtists ->
                _state.update {
                    it.copy(
                        filteredArtists = filteredArtists
                    )
                }
            }

        }
    }

    fun getArtistsByGenre(genresOrdinals: List<Int>) {
        viewModelScope.launch {
            filterArtistsByGenreUseCase.invoke(genresOrdinals).collect { filteredArtists ->
                _state.update {
                    it.copy(
                        filteredArtists = filteredArtists
                    )
                }
            }
        }
    }

    fun setSelectedGenres(genresOrdinals: List<Int>) {
        _state.update {
            it.copy(selectedGenres = genresOrdinals)
        }
    }

    fun saveUserPreferences(genres: List<Int>, artists: List<Int>){
        viewModelScope.launch{
            saveUserPreferencesUseCase.invoke(genres = genres, artists = artists)
        }
    }
}

