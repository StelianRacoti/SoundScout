package com.example.songcatalogueapp.ui.viewmodel.factory

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.example.songcatalogueapp.core.usecase.GetSongDetailsByIdUseCase
import com.example.songcatalogueapp.ui.viewmodel.SongDetailsViewModel

class SongDetailsViewModelFactory(
    private val getSongDetailsByIdUseCase: GetSongDetailsByIdUseCase
) : ViewModelProvider.Factory {

    @Suppress("UNCHECKED_CAST")
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        if (modelClass.isAssignableFrom(SongDetailsViewModel::class.java)) {
            return SongDetailsViewModel(getSongDetailsByIdUseCase) as T
        }
        throw IllegalArgumentException("Unknown ViewModel class")
    }
}