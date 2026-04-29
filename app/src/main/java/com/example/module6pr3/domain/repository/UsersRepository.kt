package com.example.module6pr3.domain.repository

import com.example.module6pr3.domain.model.User
import com.example.module6pr3.domain.model.UserDetail

interface UsersRepository {
    suspend fun getUsers(): Result<List<User>>
    suspend fun getUserDetail(id: Int): Result<UserDetail>
}
