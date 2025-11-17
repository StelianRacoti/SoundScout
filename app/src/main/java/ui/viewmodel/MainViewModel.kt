package ui.viewmodel

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import core.usecase.SetUserLoggedOutUseCase

class MainViewModel (
    private val loggedOutUseCase: SetUserLoggedOutUseCase
): ViewModel() {

    private val _setUserLoggedOut = MutableLiveData<Unit>()
    val setUserLoggedOut: LiveData<Unit>
        get() = _setUserLoggedOut

    fun setUserLoggedOut() {
        _setUserLoggedOut.value = loggedOutUseCase.invoke()
    }
}