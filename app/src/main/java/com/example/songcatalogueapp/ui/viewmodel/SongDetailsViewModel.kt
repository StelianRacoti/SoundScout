package com.example.songcatalogueapp.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.songcatalogueapp.core.model.SongDetails
import com.example.songcatalogueapp.core.usecase.GetSongDetailsByIdUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class SongDetailsViewModel @Inject constructor(
    private val getSongDetailsById: GetSongDetailsByIdUseCase
) : ViewModel() {
    private var _songDetailsState = MutableStateFlow<SongDetails?>(SongDetails())
    val songDetailsState: StateFlow<SongDetails?> = _songDetailsState

    fun getSongDetailsById(songId: Int) {

        viewModelScope.launch(Dispatchers.IO) {
            getSongDetailsById.invoke(songId).collect { songDetails ->
                _songDetailsState.value = songDetails
            }
        }
    }
}