package com.example.songcatalogueapp.ui.viewmodel.factory

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.example.songcatalogueapp.core.usecase.GetAllSongsUseCase
import com.example.songcatalogueapp.ui.viewmodel.SongListViewModel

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