package com.example.songcatalogueapp.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.songcatalogueapp.core.usecase.SetUserLoggedOutUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.SharedFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class MainViewModel @Inject constructor(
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