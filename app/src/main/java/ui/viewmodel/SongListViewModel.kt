package ui.viewmodel

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import com.example.myfirstproject.project.Song
import core.usecase.GetAllSongsUseCase

class SongListViewModel(
    private val getAllSongsUseCase: GetAllSongsUseCase
) : ViewModel() {
    private val _allSongs = MutableLiveData<List<Song>>()
    val allSongs: LiveData<List<Song>>
        get() = _allSongs

    fun getAllSongs() {
        _allSongs.value = getAllSongsUseCase.invoke()
    }
}