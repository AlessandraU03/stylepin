package com.ale.stylepin.features.auth.presentation.screens

data class LoginUiState(
    val email: String = "",
    val password: String = "",
    val isLoading: Boolean = false
)