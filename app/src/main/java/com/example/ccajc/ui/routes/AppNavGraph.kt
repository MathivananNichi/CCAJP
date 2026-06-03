package com.example.ccajc.ui.routes

import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.ccajc.ui.screens.login.LoginScreen
import com.example.ccajc.ui.screens.work_orders.WorkOrderScreen

@Composable
fun AppNavGraph() {

    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = AppRoutes.WORKORDERSCREEN
    ) {

        composable(AppRoutes.LOGIN) {
            LoginScreen(navController)
        }
        composable(AppRoutes.WORKORDERSCREEN) {
            WorkOrderScreen(navController)
        }

    }
}