package com.example.songcatalogueapp.ui.viewmodel.factory

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.example.songcatalogueapp.core.usecase.CheckUserLoggedInUseCase
import com.example.songcatalogueapp.ui.viewmodel.SplashViewModel

class SplashViewModelFactory(
    private val checkUserLoggedInUseCase: CheckUserLoggedInUseCase
) : ViewModelProvider.Factory {

    @Suppress("UNCHECKED_CAST")
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        if (modelClass.isAssignableFrom(SplashViewModel::class.java)) {
            return SplashViewModel(checkUserLoggedInUseCase) as T
        }
        throw IllegalArgumentException("Unknown ViewModel class")
    }
}