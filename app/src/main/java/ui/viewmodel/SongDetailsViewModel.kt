package ui.viewmodel

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import core.model.SongDetails
import core.usecase.GetSongDetailsByIdUseCase

class SongDetailsViewModel(
    private val getSongDetailsById: GetSongDetailsByIdUseCase
) : ViewModel() {
    private val _songDetailsById = MutableLiveData<SongDetails>()
    val songDetailsById: LiveData<SongDetails>
        get() = _songDetailsById

    fun getSongDetailsById(songId: Int) {
        _songDetailsById.value = getSongDetailsById.invoke(songId)
    }
}