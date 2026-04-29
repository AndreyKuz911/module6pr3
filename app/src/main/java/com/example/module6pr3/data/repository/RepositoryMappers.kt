package com.example.module6pr3.data.repository

import com.example.module6pr3.data.remote.dto.LoginResponseDto
import com.example.module6pr3.data.remote.dto.UserDto
import com.example.module6pr3.domain.model.AuthSession
import com.example.module6pr3.domain.model.User
import com.example.module6pr3.domain.model.UserDetail

fun LoginResponseDto.toDomain(token: String): AuthSession = AuthSession(
    userId = id,
    username = username,
    firstName = firstName,
    lastName = lastName,
    email = email,
    image = image,
    token = token
)

fun UserDto.toUser(): User = User(
    id = id,
    fullName = "$firstName $lastName",
    username = username,
    email = email,
    image = image
)

fun UserDto.toUserDetail(): UserDetail = UserDetail(
    id = id,
    firstName = firstName,
    lastName = lastName,
    username = username,
    email = email,
    image = image,
    phone = phone.orEmpty(),
    birthDate = birthDate.orEmpty(),
    company = company?.title.orEmpty(),
    address = listOfNotNull(address?.address, address?.city, address?.state, address?.country)
        .joinToString()
)
