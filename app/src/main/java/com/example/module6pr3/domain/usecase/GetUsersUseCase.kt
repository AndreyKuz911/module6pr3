package com.example.module6pr3.domain.usecase

import com.example.module6pr3.domain.model.User
import com.example.module6pr3.domain.repository.UsersRepository

class GetUsersUseCase(
    private val usersRepository: UsersRepository
) {
    suspend operator fun invoke(): Result<List<User>> = usersRepository.getUsers()
}
