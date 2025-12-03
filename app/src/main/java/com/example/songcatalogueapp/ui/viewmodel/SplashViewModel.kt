package com.example.songcatalogueapp.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.songcatalogueapp.core.usecase.CheckUserLoggedInUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.SharedFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.stateIn
import javax.inject.Inject


@HiltViewModel
class SplashViewModel @Inject constructor(
    checkUserLoggedInUseCase: CheckUserLoggedInUseCase
) : ViewModel() {
    val loggedInState: SharedFlow<Boolean> = checkUserLoggedInUseCase.invoke().stateIn(
        viewModelScope,
        SharingStarted.Eagerly, false
    )

}