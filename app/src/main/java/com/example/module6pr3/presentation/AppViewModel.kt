package com.example.module6pr3.presentation

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import com.example.module6pr3.domain.usecase.GetSavedTokenUseCase
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.launch

class AppViewModel(
    private val getSavedTokenUseCase: GetSavedTokenUseCase
) : ViewModel() {

    private val _state = MutableStateFlow<AppLaunchState>(AppLaunchState.Loading)
    val state: StateFlow<AppLaunchState> = _state.asStateFlow()

    init {
        viewModelScope.launch {
            val token = getSavedTokenUseCase().first()
            _state.value = if (token.isNullOrBlank()) {
                AppLaunchState.Unauthorized
            } else {
                AppLaunchState.Authorized
            }
        }
    }
}

sealed interface AppLaunchState {
    data object Loading : AppLaunchState
    data object Authorized : AppLaunchState
    data object Unauthorized : AppLaunchState
}

class AppViewModelFactory(
    private val getSavedTokenUseCase: GetSavedTokenUseCase
) : ViewModelProvider.Factory {
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        @Suppress("UNCHECKED_CAST")
        return AppViewModel(getSavedTokenUseCase) as T
    }
}
