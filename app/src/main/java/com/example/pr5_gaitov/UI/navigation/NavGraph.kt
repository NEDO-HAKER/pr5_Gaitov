package com.example.pr5_gaitov.UI.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.navArgument
import com.example.pr5_gaitov.UI.screens.DetailScreen
import com.example.pr5_gaitov.UI.screens.ListScreen

object Routes {
    const val LIST = "list"
    const val DETAIL = "detail/{specialtyId}"
    fun detail(id: Int) = "detail/$id"
}

@Composable
fun NavGraph(
    navController: NavHostController,
    isDarkTheme: Boolean,
    onThemeToggle: () -> Unit
) {
    NavHost(
        navController = navController,
        startDestination = Routes.LIST
    ) {
        composable(Routes.LIST) {
            ListScreen(
                isDarkTheme = isDarkTheme,
                onThemeToggle = onThemeToggle,
                onSpecialtyClick = { id ->
                    navController.navigate(Routes.detail(id))
                }
            )
        }

        composable(
            route = Routes.DETAIL,
            arguments = listOf(navArgument("specialtyId") { type = NavType.IntType })
        ) { backStackEntry ->
            val id = backStackEntry.arguments?.getInt("specialtyId") ?: 0
            DetailScreen(
                specialtyId = id,
                onBack = { navController.popBackStack() }
            )
        }
    }
}