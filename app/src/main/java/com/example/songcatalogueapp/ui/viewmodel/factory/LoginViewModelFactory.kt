package com.example.songcatalogueapp.ui.viewmodel.factory

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.example.songcatalogueapp.core.usecase.LoginUserUseCase
import com.example.songcatalogueapp.ui.viewmodel.LoginViewModel

class LoginViewModelFactory(
    private val loginUserUseCase: LoginUserUseCase
) : ViewModelProvider.Factory {

    @Suppress("UNCHECKED_CAST")
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        if (modelClass.isAssignableFrom(LoginViewModel::class.java)) {
            return LoginViewModel(loginUserUseCase) as T
        }
        throw IllegalArgumentException("Unknown ViewModel class")
    }
}