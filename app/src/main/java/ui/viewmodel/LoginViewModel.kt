package ui.viewmodel

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import core.usecase.LoginUserUseCase

class LoginViewModel(
    private val loginUserUseCase: LoginUserUseCase
) : ViewModel() {
    private val _loginUser = MutableLiveData<Boolean>()
    val loginUser: LiveData<Boolean>
        get() = _loginUser

    private val _enableButton = MutableLiveData<Boolean>()
    val enableButton: LiveData<Boolean>
        get() = _enableButton

    fun loginUser(email: String, password: String, isLoggedIn: Boolean) {
        _loginUser.value = loginUserUseCase.invoke(email, password, isLoggedIn)
    }

    fun checkFields(email: String, password: String) {
        _enableButton.value = email.isNotEmpty() &&
                password.isNotEmpty()
    }
}