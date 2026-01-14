package com.example.songcatalogueapp.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.songcatalogueapp.core.usecase.LoginUserUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.SharedFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class LoginViewModel @Inject constructor(
    private val loginUserUseCase: LoginUserUseCase
) : ViewModel() {
    private val _loginUserState = MutableSharedFlow<Boolean>()
    val loginUserState: SharedFlow<Boolean> = _loginUserState
    private val _enableButtonState = MutableSharedFlow<Boolean>()
    val enableButtonState: SharedFlow<Boolean> = _enableButtonState

    fun loginUser(email: String, password: String, isLoggedIn: Boolean) {

        viewModelScope.launch(Dispatchers.IO) {
            loginUserUseCase.invoke(email, password, isLoggedIn).collect { validCredentials ->
                _loginUserState.emit(validCredentials)
            }
        }
    }

    fun checkFields(email: String, password: String) {

        viewModelScope.launch(Dispatchers.IO) {
            _enableButtonState.emit(
                email.isNotEmpty() &&
                        password.isNotEmpty()
            )
        }
    }
}