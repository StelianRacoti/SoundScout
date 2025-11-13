package ui.viewmodel

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import core.model.ArtistDetails
import core.usecase.GetArtistDetailsByIdUseCase

class ArtistDetailsViewModel(
    private val getArtistDetailsByIdUseCase: GetArtistDetailsByIdUseCase
) : ViewModel() {
    private val _artistDetailsById = MutableLiveData<ArtistDetails>()
    val artistDetailsById: LiveData<ArtistDetails>
        get() = _artistDetailsById

    fun getArtistDetailsById(songId: Int) {
        _artistDetailsById.value = getArtistDetailsByIdUseCase.invoke(songId)
    }
}