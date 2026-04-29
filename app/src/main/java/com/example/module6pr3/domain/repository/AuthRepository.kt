package com.example.module6pr3.domain.repository

import com.example.module6pr3.domain.model.AuthSession
import kotlinx.coroutines.flow.Flow

interface AuthRepository {
    suspend fun login(username: String, password: String): Result<AuthSession>
    fun getSavedToken(): Flow<String?>
    suspend fun logout()
}
