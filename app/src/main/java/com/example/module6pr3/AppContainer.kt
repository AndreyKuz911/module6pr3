package com.example.module6pr3

import android.content.Context
import com.example.module6pr3.data.local.AuthTokenStorage
import com.example.module6pr3.data.remote.AuthApi
import com.example.module6pr3.data.remote.AuthInterceptor
import com.example.module6pr3.data.repository.AuthRepositoryImpl
import com.example.module6pr3.data.repository.UsersRepositoryImpl
import com.example.module6pr3.domain.repository.AuthRepository
import com.example.module6pr3.domain.repository.UsersRepository
import com.example.module6pr3.domain.usecase.GetSavedTokenUseCase
import com.example.module6pr3.domain.usecase.GetUserDetailUseCase
import com.example.module6pr3.domain.usecase.GetUsersUseCase
import com.example.module6pr3.domain.usecase.LoginUseCase
import com.example.module6pr3.domain.usecase.LogoutUseCase
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.SupervisorJob
import okhttp3.OkHttpClient
import okhttp3.logging.HttpLoggingInterceptor
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

class AppContainer(context: Context) {
    private val appScope = CoroutineScope(SupervisorJob() + Dispatchers.IO)
    private val tokenStorage = AuthTokenStorage(context, appScope)

    private val okHttpClient = OkHttpClient.Builder()
        .addInterceptor(AuthInterceptor(tokenStorage))
        .addInterceptor(
            HttpLoggingInterceptor().apply {
                level = HttpLoggingInterceptor.Level.BODY
            }
        )
        .build()

    private val retrofit = Retrofit.Builder()
        .baseUrl("https://dummyjson.com/")
        .client(okHttpClient)
        .addConverterFactory(GsonConverterFactory.create())
        .build()

    private val authApi: AuthApi = retrofit.create(AuthApi::class.java)

    private val authRepository: AuthRepository = AuthRepositoryImpl(authApi, tokenStorage)
    private val usersRepository: UsersRepository = UsersRepositoryImpl(authApi)

    val getSavedTokenUseCase = GetSavedTokenUseCase(authRepository)
    val loginUseCase = LoginUseCase(authRepository)
    val logoutUseCase = LogoutUseCase(authRepository)
    val getUsersUseCase = GetUsersUseCase(usersRepository)
    val getUserDetailUseCase = GetUserDetailUseCase(usersRepository)
}
