package com.example.module6pr3.domain.model

data class AuthSession(
    val userId: Int,
    val username: String,
    val firstName: String,
    val lastName: String,
    val email: String,
    val image: String?,
    val token: String
)
