package com.terragonlabs.familytree.presentation.common.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.navArgument
import com.terragonlabs.familytree.presentation.home.HomeScreen
import com.terragonlabs.familytree.presentation.tree.TreeScreen

@Composable
fun NavGraph(
    navController: NavHostController,
    startDestination: String = Screen.Home.route
) {
    NavHost(
        navController = navController,
        startDestination = startDestination
    ) {
        composable(Screen.Home.route) {
            HomeScreen(
                onNavigateToTree = { personId ->
                    navController.navigate(Screen.TreeWithPerson.createRoute(personId))
                },
                onNavigateToPerson = { personId ->
                    navController.navigate(Screen.Person.createRoute(personId))
                },
                onNavigateToPhotos = {
                    navController.navigate(Screen.Photos.route)
                },
                onNavigateToSearch = {
                    navController.navigate(Screen.Search.route)
                }
            )
        }

        composable(Screen.Tree.route) {
            TreeScreen(
                personId = null,
                onNavigateToPerson = { personId ->
                    navController.navigate(Screen.Person.createRoute(personId))
                },
                onNavigateBack = {
                    navController.popBackStack()
                }
            )
        }

        composable(
            route = Screen.TreeWithPerson.route,
            arguments = listOf(
                navArgument("personId") { type = NavType.StringType }
            )
        ) { backStackEntry ->
            val personId = backStackEntry.arguments?.getString("personId")
            TreeScreen(
                personId = personId,
                onNavigateToPerson = { id ->
                    navController.navigate(Screen.Person.createRoute(id))
                },
                onNavigateBack = {
                    navController.popBackStack()
                }
            )
        }

        // Additional screens to be implemented
        // composable(Screen.Person.route) { ... }
        // composable(Screen.Photos.route) { ... }
        // etc.
    }
}
