package com.example.module6pr3.presentation.users

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import com.example.module6pr3.domain.model.User
import com.example.module6pr3.domain.usecase.GetUsersUseCase
import com.example.module6pr3.presentation.UiState
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class UsersListViewModel(
    private val getUsersUseCase: GetUsersUseCase
) : ViewModel() {

    private val _state = MutableStateFlow<UiState<List<User>>>(UiState.Loading)
    val state: StateFlow<UiState<List<User>>> = _state.asStateFlow()

    init {
        loadUsers()
    }

    fun loadUsers() {
        viewModelScope.launch {
            _state.value = UiState.Loading
            getUsersUseCase()
                .onSuccess { users ->
                    _state.value = UiState.Success(users)
                }
                .onFailure { error ->
                    _state.value = UiState.Error(
                        error.message ?: "Не удалось загрузить список пользователей"
                    )
                }
        }
    }
}

class UsersListViewModelFactory(
    private val getUsersUseCase: GetUsersUseCase
) : ViewModelProvider.Factory {
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        @Suppress("UNCHECKED_CAST")
        return UsersListViewModel(getUsersUseCase) as T
    }
}
