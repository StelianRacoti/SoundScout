package com.example.songcatalogueapp.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.myfirstproject.project.Song
import com.example.songcatalogueapp.core.usecase.GetSongByIDUseCase
import com.example.songcatalogueapp.core.usecase.GetSongDetailsByIdUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class DetailsViewModel @Inject constructor(
    private val getSongByIdUseCase: GetSongByIDUseCase
) : ViewModel() {

    private val _song = MutableStateFlow<Song?>(null)
    val song = _song.asStateFlow()

    fun loadSong(songId: Int) {

        viewModelScope.launch {
            getSongByIdUseCase(songId)
                .collect { songItem ->
                    _song.value = songItem
                }
        }
    }
}