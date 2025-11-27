package com.example.songcatalogueapp.ui.viewmodel.factory

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.example.songcatalogueapp.core.usecase.SetUserLoggedOutUseCase
import com.example.songcatalogueapp.ui.viewmodel.MainViewModel

class MainViewModelFactory(
    private val loggedOutUseCase: SetUserLoggedOutUseCase
) : ViewModelProvider.Factory {

    @Suppress("UNCHECKED_CAST")
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        if (modelClass.isAssignableFrom(MainViewModel::class.java)) {
            return MainViewModel(loggedOutUseCase) as T
        }
        throw IllegalArgumentException("Unknown ViewModel class")
    }
}