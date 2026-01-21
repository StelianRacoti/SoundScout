package com.example.songcatalogueapp.ui.viewmodel

import android.util.Patterns
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.songcatalogueapp.core.usecase.RegisterUserUseCase
import com.example.songcatalogueapp.util.AuthError
import com.example.songcatalogueapp.util.AuthStatus
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.SharedFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class RegisterViewModel @Inject constructor(
    private val registerUserUseCase: RegisterUserUseCase
) : ViewModel() {
    private val _validCredentials = MutableSharedFlow<AuthStatus>()
    val validCredentials: SharedFlow<AuthStatus>
        get() = _validCredentials

    fun validateFields(
        nameSurname: String,
        nickname: String,
        email: String,
        password: String,
        confirmPassword: String
    ) {

        viewModelScope.launch {
            val validEmail = validateEmail(email)
            val validPassword = validatePassword(password)
            val validConfirmPassword = validateConfirmPassword(password, confirmPassword)
            val validNameSurname = nameSurname.isNotEmpty()
            val validNickname = nickname.isNotEmpty()

            if (!validNameSurname) {
                _validCredentials.emit(AuthStatus.AuthError(AuthError.INVALID_NAME))
            } else if (!validNickname) {
                _validCredentials.emit(AuthStatus.AuthError(AuthError.INVALID_NICKNAME))
            } else if (!validEmail) {
                _validCredentials.emit(AuthStatus.AuthError(AuthError.INVALID_EMAIL))
            } else if (!validPassword) {
                _validCredentials.emit(AuthStatus.AuthError(AuthError.INVALID_PASSWORD))
            } else if (!validConfirmPassword) {
                _validCredentials.emit(AuthStatus.AuthError(AuthError.MISMATCHED_PASSWORDS))
            } else {
                registerUserUseCase.invoke(
                    email = email,
                    password = password,
                    nickname = nickname,
                    name = nameSurname
                )
                _validCredentials.emit(AuthStatus.AuthSuccess())
            }
        }

    }

    private fun validateConfirmPassword(
        password: String,
        confirmedPassword: String
    ): Boolean {

        if (password != confirmedPassword) {
            return false
        } else {
            return true
        }
    }

    private fun validateEmail(email: String): Boolean {

        return when {
            email.isEmpty() -> {
                false
            }

            email.length < 4 -> {
                false
            }

            !email.matches(Regex("^[A-Za-z0-9@._-]+\$")) -> {
                false
            }

            !Patterns.EMAIL_ADDRESS.matcher(email).matches() -> {
                false
            }

            else -> {
                true
            }
        }

    }

    private fun validatePassword(password: String): Boolean {

        return when {
            password.isEmpty() -> {
                false
            }

            password.length < 8 -> {
                false
            }

            !password.matches(Regex(".*[A-Z].*")) -> {
                false
            }

            !password.matches(Regex(".*[a-z].*")) -> {
                false
            }

            !password.matches(Regex(".*\\d.*")) -> {
                false
            }

            !password.matches(Regex(".*[!@#\$%^&*()_+\\-=\\[\\]{};':\"\\\\|,.<>/?].*")) -> {
                false
            }

            else -> {
                true
            }
        }
    }
}