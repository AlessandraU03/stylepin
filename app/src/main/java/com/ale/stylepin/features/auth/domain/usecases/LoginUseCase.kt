package com.ale.stylepin.features.auth.domain.usecases

import com.ale.stylepin.features.auth.domain.entities.User
import com.ale.stylepin.features.auth.domain.repositories.AuthRepository

class LoginUseCase(
    private val repository: AuthRepository
) {
    suspend operator fun invoke(email: String, password: String): Result<User> {
        return try {
            val user = repository.login(email, password)
            Result.success(user)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
}