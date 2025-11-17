package ui.viewmodel

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import core.usecase.CheckUserLoggedInUseCase

class SplashViewModel(
    private val checkUserLoggedInUseCase: CheckUserLoggedInUseCase
) : ViewModel() {
    private val _isLoggedIn = MutableLiveData<Boolean>()
    val isLoggedIn: LiveData<Boolean>
        get() = _isLoggedIn

    fun checkUserLoggedIn() {
        _isLoggedIn.value = checkUserLoggedInUseCase.invoke()
    }
}