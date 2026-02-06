package com.ale.stylepin.features.auth.data.repositories

import android.util.Log
import com.ale.stylepin.core.network.AuthApiService
import com.ale.stylepin.features.auth.data.datasources.remote.mapper.toDomain
import com.ale.stylepin.features.auth.data.datasources.remote.model.LoginRequest
import com.ale.stylepin.features.auth.domain.entities.User
import com.ale.stylepin.features.auth.domain.repositories.AuthRepository

class AuthRepositoryImpl(
    private val api: AuthApiService
) : AuthRepository {

    override suspend fun login(email: String, password: String): User {
        val response = api.login(LoginRequest(email, password))
        Log.d("AuthRepository", "Login exitoso: ${response.user.username}")

        // Usamos el mapper para devolver la entidad de dominio
        return response.user.toDomain(response.token)
    }

    override suspend fun register(username: String, email: String, password: String, fullName: String): User {
        // Implementación siguiendo la misma lógica de Ali
        TODO("Not yet implemented")
    }
}