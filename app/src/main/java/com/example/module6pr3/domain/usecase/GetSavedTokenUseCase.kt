package com.example.module6pr3.domain.usecase

import com.example.module6pr3.domain.repository.AuthRepository
import kotlinx.coroutines.flow.Flow

class GetSavedTokenUseCase(
    private val authRepository: AuthRepository
) {
    operator fun invoke(): Flow<String?> = authRepository.getSavedToken()
}
