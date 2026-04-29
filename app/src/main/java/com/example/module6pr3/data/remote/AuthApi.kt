package com.example.module6pr3.data.remote

import com.example.module6pr3.data.remote.dto.LoginRequestDto
import com.example.module6pr3.data.remote.dto.LoginResponseDto
import com.example.module6pr3.data.remote.dto.UserDto
import com.example.module6pr3.data.remote.dto.UsersResponseDto
import retrofit2.http.Body
import retrofit2.http.GET
import retrofit2.http.POST
import retrofit2.http.Path

interface AuthApi {
    @POST("auth/login")
    suspend fun login(@Body request: LoginRequestDto): LoginResponseDto

    @GET("users")
    suspend fun getUsers(): UsersResponseDto

    @GET("users/{id}")
    suspend fun getUserById(@Path("id") id: Int): UserDto
}
