package com.example.songcatalogueapp.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.songcatalogueapp.core.model.ArtistDetails
import com.example.songcatalogueapp.core.usecase.GetArtistDetailsByIdUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class ArtistDetailsViewModel @Inject constructor(
    private val getArtistDetailsByIdUseCase: GetArtistDetailsByIdUseCase
) : ViewModel() {
    private val _artistDetailsState = MutableStateFlow<ArtistDetails?>(ArtistDetails(artistId = 1))
    val artistDetailsState: StateFlow<ArtistDetails?> = _artistDetailsState


    fun getArtistDetailsById(songId: Int) {

        viewModelScope.launch(Dispatchers.IO) {
            getArtistDetailsByIdUseCase.invoke(songId).collect { artistDetails ->
                _artistDetailsState.value = artistDetails
            }
        }
    }
}