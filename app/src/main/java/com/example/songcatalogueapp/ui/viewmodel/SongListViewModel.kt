package com.example.songcatalogueapp.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.songcatalogueapp.core.usecase.FilterSongsByQueryUseCase
import com.example.songcatalogueapp.core.usecase.GetAllSongsUseCase
import com.example.songcatalogueapp.core.usecase.GetFavouriteSongsUseCase
import com.example.songcatalogueapp.core.usecase.SaveFavouriteSongsUseCase
import com.example.songcatalogueapp.ui.SongListState
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class SongListViewModel @Inject constructor(
    private val getAllSongsUseCase: GetAllSongsUseCase,
    private val filterSongsByQueryUseCase: FilterSongsByQueryUseCase,
    private val getFavouriteSongsUseCase: GetFavouriteSongsUseCase,
    private val saveFavouriteSongsUseCase: SaveFavouriteSongsUseCase
) : ViewModel() {

    private val _state = MutableStateFlow(SongListState(isLoading = true))
    val state: StateFlow<SongListState> = _state

    init {
        loadSongs()
        observeFavouriteSongs()
    }

    private fun loadSongs() {

        viewModelScope.launch {
            getAllSongsUseCase().collect { allSongs ->
                _state.update {
                    it.copy(
                        songList = allSongs,
                        searchResults = allSongs, // initial display is all songs
                        isLoading = false
                    )
                }
            }
        }
    }

    fun onSearchQueryChange(query: String) {

        _state.update { it.copy(searchQuery = query) }

        viewModelScope.launch {
            val filtered = if (query.isBlank()) {
                _state.value.songList // show all songs
            } else {
                filterSongsByQueryUseCase(query).first() // filtered list
            }

            _state.update {
                it.copy(searchResults = filtered)
            }
        }
    }

    private fun observeFavouriteSongs(){
        viewModelScope.launch {
            getFavouriteSongsUseCase().collect { favouritesIds ->
                _state.update {
                    it.copy(favouriteSongs = favouritesIds ?: emptyList())
                }

            }
        }
    }

    fun toggleFavouriteSongSongList(songId: Int) {
        viewModelScope.launch{
            val currentFavourties = _state.value.favouriteSongs

            val updatedFavourites =
                if(songId in currentFavourties) {
                    currentFavourties - songId
                } else {
                    currentFavourties + songId
                }

            saveFavouriteSongsUseCase(updatedFavourites)
            _state.update {
                it.copy(favouriteSongs = updatedFavourites)
            }
        }
    }
}
