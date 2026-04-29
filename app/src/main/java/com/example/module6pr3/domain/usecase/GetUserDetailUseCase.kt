package com.example.module6pr3.domain.usecase

import com.example.module6pr3.domain.model.UserDetail
import com.example.module6pr3.domain.repository.UsersRepository

class GetUserDetailUseCase(
    private val usersRepository: UsersRepository
) {
    suspend operator fun invoke(id: Int): Result<UserDetail> = usersRepository.getUserDetail(id)
}
