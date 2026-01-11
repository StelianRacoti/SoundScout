package com.example.songcatalogueapp.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.songcatalogueapp.core.usecase.GetAllSongsUseCase
import com.example.songcatalogueapp.ui.SongListState
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class SongListViewModel @Inject constructor(
    val getAllSongsUseCase: GetAllSongsUseCase
) : ViewModel() {

    private val _state = MutableStateFlow(SongListState())
    val state: StateFlow<SongListState>
        get() = _state

    init {
        getAllSongs()
    }

    private fun getAllSongs() {
        viewModelScope.launch {
            _state.update { it.copy(isLoading = true) }

            delay(DELAY_MS)

            getAllSongsUseCase().collect { songs ->
                _state.update {
                    it.copy(
                        songList = songs,
                        isLoading = false
                    )
                }
            }
        }
    }

    private fun onSearchQueryChange(query: String) {
        val filtered = state.value.songList.filter {
            it.title.contains(query, ignoreCase = true) ||
                    it.artist.contains(query, ignoreCase = true)
        }

        _state.update {
            it.copy(
                searchQuery = query,
                filteredSongs = filtered
            )
        }
    }

    companion object {
        private const val DELAY_MS = 2_000L
    }

}