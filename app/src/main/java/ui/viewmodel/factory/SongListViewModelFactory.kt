package ui.viewmodel.factory

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import core.usecase.GetAllSongsUseCase
import ui.viewmodel.SongListViewModel

class SongListViewModelFactory(
    private val getAllSongsUseCase: GetAllSongsUseCase
) : ViewModelProvider.Factory {

    @Suppress("UNCHECKED_CAST")
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        if (modelClass.isAssignableFrom(SongListViewModel::class.java)) {
            return SongListViewModel(getAllSongsUseCase) as T
        }
        throw IllegalArgumentException("Unknown ViewModel class")
    }
}