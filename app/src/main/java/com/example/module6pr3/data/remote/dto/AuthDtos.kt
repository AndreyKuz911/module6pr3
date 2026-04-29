package com.example.module6pr3.data.remote.dto

data class LoginRequestDto(
    val username: String,
    val password: String
)

data class LoginResponseDto(
    val id: Int,
    val username: String,
    val firstName: String,
    val lastName: String,
    val email: String,
    val image: String?,
    val accessToken: String? = null,
    val token: String? = null
)

data class UsersResponseDto(
    val users: List<UserDto>
)

data class UserDto(
    val id: Int,
    val firstName: String,
    val lastName: String,
    val maidenName: String? = null,
    val email: String,
    val username: String,
    val image: String?,
    val phone: String? = null,
    val birthDate: String? = null,
    val university: String? = null,
    val company: CompanyDto? = null,
    val address: AddressDto? = null
)

data class CompanyDto(
    val title: String? = null,
    val department: String? = null
)

data class AddressDto(
    val address: String? = null,
    val city: String? = null,
    val state: String? = null,
    val country: String? = null
)
