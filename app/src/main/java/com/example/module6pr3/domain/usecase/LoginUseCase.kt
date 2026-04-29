package com.example.module6pr3.domain.usecase

import com.example.module6pr3.domain.model.AuthSession
import com.example.module6pr3.domain.repository.AuthRepository

class LoginUseCase(
    private val authRepository: AuthRepository
) {
    suspend operator fun invoke(username: String, password: String): Result<AuthSession> {
        return authRepository.login(username, password)
    }
}
