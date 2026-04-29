package com.example.module6pr3.data.repository

import com.example.module6pr3.data.remote.AuthApi
import com.example.module6pr3.domain.model.User
import com.example.module6pr3.domain.model.UserDetail
import com.example.module6pr3.domain.repository.UsersRepository
import com.example.module6pr3.domain.util.AppException
import java.io.IOException
import retrofit2.HttpException

class UsersRepositoryImpl(
    private val api: AuthApi
) : UsersRepository {

    override suspend fun getUsers(): Result<List<User>> {
        return try {
            Result.success(api.getUsers().users.map { it.toUser() })
        } catch (exception: HttpException) {
            val message = if (exception.code() == 401) {
                "Сессия истекла. Войдите заново"
            } else {
                "Не удалось загрузить список пользователей"
            }
            Result.failure(AppException(message))
        } catch (_: IOException) {
            Result.failure(AppException("Нет соединения"))
        } catch (exception: Exception) {
            Result.failure(AppException(exception.message ?: "Не удалось загрузить список пользователей"))
        }
    }

    override suspend fun getUserDetail(id: Int): Result<UserDetail> {
        return try {
            Result.success(api.getUserById(id).toUserDetail())
        } catch (exception: HttpException) {
            val message = if (exception.code() == 401) {
                "Сессия истекла. Войдите заново"
            } else {
                "Не удалось загрузить пользователя"
            }
            Result.failure(AppException(message))
        } catch (_: IOException) {
            Result.failure(AppException("Нет соединения"))
        } catch (exception: Exception) {
            Result.failure(AppException(exception.message ?: "Не удалось загрузить пользователя"))
        }
    }
}
