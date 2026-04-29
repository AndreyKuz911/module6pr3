package com.example.module6pr3.presentation.users

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import com.example.module6pr3.domain.model.UserDetail
import com.example.module6pr3.domain.usecase.GetUserDetailUseCase
import com.example.module6pr3.domain.usecase.LogoutUseCase
import com.example.module6pr3.presentation.UiState
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class UserDetailViewModel(
    private val userId: Int,
    private val getUserDetailUseCase: GetUserDetailUseCase,
    private val logoutUseCase: LogoutUseCase
) : ViewModel() {

    private val _state = MutableStateFlow<UiState<UserDetail>>(UiState.Loading)
    val state: StateFlow<UiState<UserDetail>> = _state.asStateFlow()

    init {
        loadUser()
    }

    fun loadUser() {
        viewModelScope.launch {
            _state.value = UiState.Loading
            getUserDetailUseCase(userId)
                .onSuccess { user ->
                    _state.value = UiState.Success(user)
                }
                .onFailure { error ->
                    _state.value = UiState.Error(error.message ?: "Не удалось загрузить пользователя")
                }
        }
    }

    fun logout(onLoggedOut: () -> Unit) {
        viewModelScope.launch {
            logoutUseCase()
            onLoggedOut()
        }
    }
}

class UserDetailViewModelFactory(
    private val userId: Int,
    private val getUserDetailUseCase: GetUserDetailUseCase,
    private val logoutUseCase: LogoutUseCase
) : ViewModelProvider.Factory {
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        @Suppress("UNCHECKED_CAST")
        return UserDetailViewModel(userId, getUserDetailUseCase, logoutUseCase) as T
    }
}
