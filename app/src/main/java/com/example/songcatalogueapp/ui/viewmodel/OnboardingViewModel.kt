package com.example.songcatalogueapp.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.songcatalogueapp.core.usecase.FilterArtistsByGenreUseCase
import com.example.songcatalogueapp.core.usecase.FilterArtistsByNameUseCase
import com.example.songcatalogueapp.core.usecase.GetAllArtistsUseCase
import com.example.songcatalogueapp.core.usecase.SaveUserPreferencesUseCase
import com.example.songcatalogueapp.ui.OnboardingState
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class OnboardingViewModel @Inject constructor(
    private val getAllArtistsUseCase: GetAllArtistsUseCase,
    private val filterArtistsByNameUseCase: FilterArtistsByNameUseCase,
    private val filterArtistsByGenreUseCase: FilterArtistsByGenreUseCase,
    private val saveUserPreferencesUseCase: SaveUserPreferencesUseCase,
) : ViewModel() {

    private val _state = MutableStateFlow(OnboardingState())
    val state: StateFlow<OnboardingState> = _state

    fun getAllArtists() {

        viewModelScope.launch {
            getAllArtistsUseCase().collect { artists ->
                _state.update {
                    it.copy(
                        artists = artists,
                        searchResults = emptyList()
                    )
                }
                applyGenreFilter()
            }
        }
    }

    fun setSelectedGenres(genres: List<Int>) {

        _state.update { it.copy(selectedGenres = genres) }
        applyGenreFilter()
    }

    private fun applyGenreFilter() {

        val current = _state.value

        // No artists yet, then do nothing
        if (current.artists.isEmpty()) return

        viewModelScope.launch {
            val result =
                if (current.selectedGenres.isEmpty()) {
                    current.artists
                } else {
                    filterArtistsByGenreUseCase(current.selectedGenres).first()
                }

            _state.update {
                it.copy(suggestedArtists = result)
            }
        }
    }

    fun onSearchQueryChange(query: String) {

        _state.update { it.copy(searchQuery = query) }

        if (query.isBlank()) {
            _state.update { it.copy(searchResults = emptyList()) }
            return
        }

        viewModelScope.launch {
            val result = filterArtistsByNameUseCase(query).first()
            _state.update {
                it.copy(searchResults = result)
            }
        }
    }

    fun saveUserPreferences(genres: List<Int>, artists: List<Int>) {

        viewModelScope.launch {
            saveUserPreferencesUseCase(genres = genres, artists = artists)
        }
    }
}


