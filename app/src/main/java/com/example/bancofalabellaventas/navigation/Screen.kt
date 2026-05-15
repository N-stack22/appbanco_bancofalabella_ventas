package com.example.bancofalabellaventas.navigation

sealed class Screen(val route: String) {
    object Login : Screen("login")
    object CarteraDiaria : Screen("cartera_diaria")
}