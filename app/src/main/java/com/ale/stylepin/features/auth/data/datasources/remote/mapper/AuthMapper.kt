package com.ale.stylepin.features.auth.data.datasources.remote.mapper

import com.ale.stylepin.features.auth.data.datasources.remote.model.UserDTO
import com.ale.stylepin.features.auth.domain.entities.User

fun UserDTO.toDomain(token: String): User {
    return User(
        id = this.id,
        username = this.username,
        email = this.email,
        token = token
    )
}