package com.ale.stylepin.core.di

import android.content.Context
import com.ale.stylepin.BuildConfig
import com.ale.stylepin.core.network.AuthApiService
import com.ale.stylepin.features.auth.data.repositories.AuthRepositoryImpl
import com.ale.stylepin.features.auth.domain.repositories.AuthRepository
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

class AppContainer(context: Context) {

    private fun createRetrofit(baseUrl: String): Retrofit {
        return Retrofit.Builder()
            .baseUrl(baseUrl)
            .addConverterFactory(GsonConverterFactory.create())
            .build()
    }

    // Usamos la URL que definiste en los flavors del build.gradle
    private val authRetrofit = createRetrofit(BuildConfig.BASE_URL_AUTH)

    val authApiService: AuthApiService by lazy {
        authRetrofit.create(AuthApiService::class.java)
    }

    val authRepository: AuthRepository by lazy {
        AuthRepositoryImpl(authApiService)
    }
}