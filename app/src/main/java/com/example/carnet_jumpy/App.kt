package com.example.carnet_jumpy

import androidx.compose.runtime.Composable
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.carnet_jumpy.ui.screens.HomeScreen
import com.example.carnet_jumpy.ui.screens.KilometersScreen

@Composable
fun App() {
    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = "home"
    ) {
        composable("home") {
            HomeScreen(
                onEmployeeClick = { employee ->
                    navController.navigate("kilometers/$employee")
                }
            )
        }

        composable(
            route = "kilometers/{employee}",
            arguments = listOf(
                navArgument("employee") { type = NavType.StringType }
            )
        ) { backStackEntry ->
            val employee = backStackEntry.arguments?.getString("employee") ?: ""
            KilometersScreen(
                employeeName = employee,
                onBackClick = {
                    navController.popBackStack()
                }
            )
        }
    }
}
