package com.ale.stylepin.features.auth.di

import com.ale.stylepin.core.di.AppContainer
import com.ale.stylepin.features.auth.domain.usecases.LoginUseCase
import com.ale.stylepin.features.auth.presentation.viewmodels.LoginViewModelFactory

class AuthModule(private val appContainer: AppContainer) {

    private fun provideLoginUseCase(): LoginUseCase {
        return LoginUseCase(appContainer.authRepository)
    }

    fun provideLoginViewModelFactory(): LoginViewModelFactory {
        return LoginViewModelFactory(loginUseCase = provideLoginUseCase())
    }
}