package com.example.songcatalogueapp.ui.viewmodel.factory

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.example.songcatalogueapp.core.usecase.GetArtistDetailsByIdUseCase
import com.example.songcatalogueapp.ui.viewmodel.ArtistDetailsViewModel

class ArtistDetailsViewModelFactory(
    private val getArtistDetailsByIdUseCase: GetArtistDetailsByIdUseCase
) : ViewModelProvider.Factory {

    @Suppress("UNCHECKED_CAST")
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        if (modelClass.isAssignableFrom(ArtistDetailsViewModel::class.java)) {
            return ArtistDetailsViewModel(getArtistDetailsByIdUseCase) as T
        }
        throw IllegalArgumentException("Unknown ViewModel class")
    }
}