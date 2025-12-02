package com.example.songcatalogueapp.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.myfirstproject.project.Song
import com.example.songcatalogueapp.core.usecase.GetAllSongsUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.onEach
import kotlinx.coroutines.flow.onStart
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.plus
import javax.inject.Inject

@HiltViewModel
class SongListViewModel @Inject constructor(
    getAllSongsUseCase: GetAllSongsUseCase
) : ViewModel() {

    private val _isLoadingState = MutableStateFlow(true)
    val isLoadingState: StateFlow<Boolean> = _isLoadingState
    val allSongsState: StateFlow<List<Song>> = getAllSongsUseCase.invoke()
        .onStart { _isLoadingState.value = true } // start the loading when the emission starts
        .onEach { _isLoadingState.value = false } // stop loading when the first value is emitted
        .stateIn(
            viewModelScope + Dispatchers.IO,
            SharingStarted.Eagerly,
            listOf()
        )

}