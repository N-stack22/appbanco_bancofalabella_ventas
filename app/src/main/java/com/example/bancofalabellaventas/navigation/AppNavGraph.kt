package com.example.bancofalabellaventas.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.bancofalabellaventas.view.auth.LoginScreen
import com.example.bancofalabellaventas.view.cartera.CarteraDiariaScreen

@Composable
fun AppNavGraph(
    navController: NavHostController = rememberNavController()
) {
    NavHost(
        navController = navController,
        startDestination = Screen.Login.route
    ) {
        composable(route = Screen.Login.route) {
            LoginScreen(
                onLoginSuccess = {
                    navController.navigate(Screen.CarteraDiaria.route) {
                        popUpTo(Screen.Login.route) {
                            inclusive = true
                        }
                    }
                }
            )
        }

        composable(route = Screen.CarteraDiaria.route) {
            CarteraDiariaScreen(
                onLogout = {
                    navController.navigate(Screen.Login.route) {
                        popUpTo(Screen.CarteraDiaria.route) {
                            inclusive = true
                        }
                    }
                }
            )
        }
    }
}