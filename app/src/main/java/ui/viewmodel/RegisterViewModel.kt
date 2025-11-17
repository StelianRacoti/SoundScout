package ui.viewmodel

import android.util.Patterns
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import core.usecase.RegisterUserUseCase
import util.AuthError
import util.AuthStatus

class RegisterViewModel(
    private val registerUserUseCase: RegisterUserUseCase
) : ViewModel() {
    private val _registerUser = MutableLiveData<Unit>()
    val registerUser: LiveData<Unit>
        get() = _registerUser

    private val _validCredentials = MutableLiveData<AuthStatus>()
    val validCredentials: LiveData<AuthStatus>
        get() = _validCredentials

    fun registerUser(email: String, password: String) {
        _registerUser.value = registerUserUseCase.invoke(email, password)
    }

    fun validateFields(
        nameSurname: String,
        nickname: String,
        email: String,
        password: String,
        confirmPassword: String
    ) {
        val validEmail = validateEmail(email)
        val validPassword = validatePassword(password)
        val validConfirmPassword = validateConfirmPassword(password, confirmPassword)
        val validNameSurname = nameSurname.isNotEmpty()
        val validNickname = nickname.isNotEmpty()

        if (!validNameSurname) {
            _validCredentials.value = AuthStatus.AuthError(AuthError.INVALID_NAME)
        } else if (!validNickname) {
            _validCredentials.value = AuthStatus.AuthError(AuthError.INVALID_NICKNAME)
        } else if (!validEmail) {
            _validCredentials.value = AuthStatus.AuthError(AuthError.INVALID_EMAIL)
        } else if (!validPassword) {
            _validCredentials.value = AuthStatus.AuthError(AuthError.INVALID_PASSWORD)
        } else if (!validConfirmPassword) {
            _validCredentials.value = AuthStatus.AuthError(AuthError.MISMATCHED_PASSWORDS)
        } else {
            _validCredentials.value = AuthStatus.AuthSuccess()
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