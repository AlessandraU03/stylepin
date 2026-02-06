package com.alilopez.demo.core.network

import com.alilopez.demo.features.auth.data.datasources.remote.model.AuthResponse
import com.alilopez.demo.features.auth.data.datasources.remote.model.LoginRequest
import com.alilopez.demo.features.auth.data.datasources.remote.model.RegisterRequest
import retrofit2.http.Body
import retrofit2.http.POST

interface AuthApiService {
    @POST("login")
    suspend fun login(@Body request: LoginRequest): AuthResponse

    @POST("register")
    suspend fun register(@Body request: RegisterRequest): AuthResponse
}