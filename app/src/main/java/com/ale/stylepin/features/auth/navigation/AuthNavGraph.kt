package com.ale.stylepin.features.auth.navigation

import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavGraphBuilder
import androidx.navigation.NavHostController
import androidx.navigation.compose.composable
import com.ale.stylepin.core.navigation.*
import com.ale.stylepin.features.auth.presentation.screens.LoginScreen
import com.ale.stylepin.features.auth.presentation.screens.RegisterScreen
import com.ale.stylepin.features.auth.presentation.viewmodels.LoginViewModel

class AuthNavGraph : FeatureNavGraph {
    override fun registerGraph(navGraphBuilder: NavGraphBuilder, navController: NavHostController) {

        navGraphBuilder.composable<Login> {
            val loginViewModel: LoginViewModel = viewModel()
            LoginScreen(
                viewModel = loginViewModel,
                onClickLogin = { navController.navigate(Home) },
                onClickRegister = { navController.navigate(Register) }
            )
        }

        navGraphBuilder.composable<Register> {
            RegisterScreen(
                onBack = { navController.navigateUp() }
            )
        }
    }
}