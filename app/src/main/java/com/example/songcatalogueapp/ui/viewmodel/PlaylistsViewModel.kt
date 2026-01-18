package com.example.songcatalogueapp.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.songcatalogueapp.core.model.Playlist
import com.example.songcatalogueapp.core.usecase.GetFavouriteSongsUseCase
import com.example.songcatalogueapp.core.usecase.GetPlaylistsUseCase
import com.example.songcatalogueapp.core.usecase.GetSongsForPlaylistUseCase
import com.example.songcatalogueapp.core.usecase.SaveFavouriteSongsUseCase
import com.example.songcatalogueapp.ui.PlaylistsPageState
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class PlaylistsViewModel @Inject constructor(
    private val getPlaylistsUseCase: GetPlaylistsUseCase,
    private val getSongsForPlaylistUseCase: GetSongsForPlaylistUseCase,
    private val getFavouriteSongsUseCase: GetFavouriteSongsUseCase,
    private val saveFavouriteSongsUseCase: SaveFavouriteSongsUseCase
) : ViewModel() {

    private val _state = MutableStateFlow(PlaylistsPageState())
    val state: StateFlow<PlaylistsPageState> = _state

    init {
        observePlaylists()
        observeFavouriteSongs()
    }

    private fun observePlaylists() {
        viewModelScope.launch {
            getPlaylistsUseCase().collect { playlists ->
                _state.update {
                    it.copy(
                        playlistsList = playlists
                    )
                }
            }
        }
    }

    fun selectPlaylist(playlist: Playlist) {
        viewModelScope.launch {
            // Convert SongDetails to Song using your existing usecase
            val songs = getSongsForPlaylistUseCase(playlist.id).first()

            _state.update {
                it.copy(
                    selectedPlaylistSongs = songs,
                    selectedPLaylist = playlist
                )
            }
        }
    }

    fun clearSelectedPlaylist() {

        observePlaylists()
        _state.update {
            it.copy(selectedPlaylistSongs = emptyList(), selectedPLaylist = null)
        }
    }

    fun toggleFavouriteSongPlaylist(songId: Int) {
        viewModelScope.launch {
            val currentFavourites = _state.value.favouriteSongs

            val updatedFavourites =
                if (songId in currentFavourites) {
                    currentFavourites - songId
                } else {
                    currentFavourites + songId
                }

            // Persist
            saveFavouriteSongsUseCase(updatedFavourites)

            // Update UI state immediately
            _state.update {
                it.copy(favouriteSongs = updatedFavourites)
            }
        }
    }

    private fun observeFavouriteSongs(){
        viewModelScope.launch {
            getFavouriteSongsUseCase().collect { favouritesIds ->
                _state.update {
                    it.copy(favouriteSongs = favouritesIds)
                }

            }
        }
    }


}