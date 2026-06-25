package com.example.proyectominex.navigation

import androidx.compose.runtime.Composable
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.compose.*
import com.example.proyectominex.ui.*
import com.example.proyectominex.viewmodel.AuthViewModel

@Composable
fun AppNavigation() {

    val navController =
        rememberNavController()

    val authViewModel: AuthViewModel =
        viewModel()

    NavHost(
        navController = navController,
        startDestination = "login"
    ) {

        composable("login") {

            LoginScreen(
                viewModel = authViewModel,

                onLoginSuccess = {
                    navController.navigate("home")
                },

                onRegisterClick = {
                    navController.navigate("register")
                }
            )
        }

        composable("register") {

            RegisterScreen(
                viewModel = authViewModel,

                onBack = {
                    navController.popBackStack()
                }
            )
        }

        composable("home") {

            HomeScreen()
        }
    }
}