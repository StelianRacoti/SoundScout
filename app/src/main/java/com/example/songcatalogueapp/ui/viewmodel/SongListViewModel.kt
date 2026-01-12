package com.example.songcatalogueapp.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.songcatalogueapp.core.usecase.FilterSongsByQueryUseCase
import com.example.songcatalogueapp.core.usecase.GetAllSongsUseCase
import com.example.songcatalogueapp.ui.SongListState
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class SongListViewModel @Inject constructor(
    private val getAllSongsUseCase: GetAllSongsUseCase,
    private val filterSongsByQueryUseCase: FilterSongsByQueryUseCase
) : ViewModel() {

    private val _state = MutableStateFlow(SongListState(isLoading = true))
    val state: StateFlow<SongListState> = _state

    init {
        loadSongs()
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
}
