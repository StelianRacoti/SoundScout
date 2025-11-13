package ui.viewmodel.factory

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import core.usecase.CheckUserLoggedInUseCase
import ui.viewmodel.SplashViewModel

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