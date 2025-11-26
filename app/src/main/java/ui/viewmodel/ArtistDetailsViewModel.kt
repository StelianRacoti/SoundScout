package ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import core.model.ArtistDetails
import core.usecase.GetArtistDetailsByIdUseCase
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

class ArtistDetailsViewModel(
    private val getArtistDetailsByIdUseCase: GetArtistDetailsByIdUseCase
) : ViewModel() {
    private val _artistDetailsState = MutableStateFlow<ArtistDetails?>(ArtistDetails())
    val artistDetailsState: StateFlow<ArtistDetails?> = _artistDetailsState


    fun getArtistDetailsById(songId: Int) {

        viewModelScope.launch(Dispatchers.IO) {
            getArtistDetailsByIdUseCase.invoke(songId).collect { artistDetails ->
                _artistDetailsState.value = artistDetails
            }
        }
    }
}