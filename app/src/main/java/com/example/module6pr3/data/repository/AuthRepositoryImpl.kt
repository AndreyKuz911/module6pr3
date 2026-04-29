package com.example.module6pr3.data.repository

import com.example.module6pr3.data.local.AuthTokenStorage
import com.example.module6pr3.data.remote.AuthApi
import com.example.module6pr3.data.remote.dto.LoginRequestDto
import com.example.module6pr3.domain.model.AuthSession
import com.example.module6pr3.domain.repository.AuthRepository
import com.example.module6pr3.domain.util.AppException
import java.io.IOException
import kotlinx.coroutines.flow.Flow
import retrofit2.HttpException

class AuthRepositoryImpl(
    private val api: AuthApi,
    private val tokenStorage: AuthTokenStorage
) : AuthRepository {

    override suspend fun login(username: String, password: String): Result<AuthSession> {
        return try {
            val response = api.login(LoginRequestDto(username, password))
            val token = response.accessToken ?: response.token
            if (token.isNullOrBlank()) {
                Result.failure(AppException("Сервер не вернул токен авторизации"))
            } else {
                tokenStorage.saveToken(token)
                Result.success(response.toDomain(token))
            }
        } catch (exception: HttpException) {
            val message = if (exception.code() == 400 || exception.code() == 401) {
                "Неверные данные"
            } else {
                "Ошибка сервера: ${exception.code()}"
            }
            Result.failure(AppException(message))
        } catch (_: IOException) {
            Result.failure(AppException("Нет соединения"))
        } catch (exception: Exception) {
            Result.failure(AppException(exception.message ?: "Не удалось выполнить вход"))
        }
    }

    override fun getSavedToken(): Flow<String?> = tokenStorage.tokenFlow

    override suspend fun logout() {
        tokenStorage.clearToken()
    }
}
