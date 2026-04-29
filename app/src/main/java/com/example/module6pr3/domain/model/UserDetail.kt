package com.example.module6pr3.domain.model

data class UserDetail(
    val id: Int,
    val firstName: String,
    val lastName: String,
    val username: String,
    val email: String,
    val image: String?,
    val phone: String,
    val birthDate: String,
    val company: String,
    val address: String
)
