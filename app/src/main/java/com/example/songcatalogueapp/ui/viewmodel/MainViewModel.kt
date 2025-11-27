package com.example.songcatalogueapp.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.songcatalogueapp.core.usecase.SetUserLoggedOutUseCase
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.SharedFlow
import kotlinx.coroutines.launch

class MainViewModel(
    private val loggedOutUseCase: SetUserLoggedOutUseCase
) : ViewModel() {
    private val _setUserLoggedOutState = MutableSharedFlow<Unit>()
    val setUserLoggedOutState: SharedFlow<Unit> = _setUserLoggedOutState

    fun setUserLoggedOut() {
        viewModelScope.launch {
            _setUserLoggedOutState.emit(loggedOutUseCase.invoke())
        }
    }
}