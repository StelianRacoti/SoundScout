package ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import core.usecase.CheckUserLoggedInUseCase
import kotlinx.coroutines.flow.SharedFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.stateIn

class SplashViewModel(
    checkUserLoggedInUseCase: CheckUserLoggedInUseCase
) : ViewModel() {
    val loggedInState: SharedFlow<Boolean> = checkUserLoggedInUseCase.invoke().stateIn(
        viewModelScope,
        SharingStarted.Eagerly, false
    )

}