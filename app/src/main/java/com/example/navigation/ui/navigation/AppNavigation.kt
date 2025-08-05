package com.example.navigation.ui.navigation

import androidx.compose.animation.AnimatedContentTransitionScope
import androidx.compose.animation.core.tween
import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.toRoute
import com.example.navigation.ui.components.ScreenFour
import com.example.navigation.ui.components.ScreenOne
import com.example.navigation.ui.components.ScreenThree
import com.example.navigation.ui.components.ScreenTwo

@Composable
fun AppNavigation() {
    val navController = rememberNavController()
    NavHost(
        navController = navController,
        startDestination = Routes.ScreenOne(null)
    ) {
        composable<Routes.ScreenOne> { backStackEntry ->
            val screenOne: Routes.ScreenOne = backStackEntry.toRoute<Routes.ScreenOne>()
            ScreenOne(result = screenOne.randomString) { name, surname ->
                navController.navigate(Routes.ScreenTwo(name, surname))
            }
        }
        composable<Routes.ScreenTwo> { backStackEntry ->
            val screenTwo = backStackEntry.toRoute<Routes.ScreenTwo>()
            ScreenTwo(name = screenTwo.name, surname = screenTwo.surname) {
                navController.navigate(Routes.ScreenThree(title = it))

            }
        }

        composable<Routes.ScreenThree> { backStackEntry ->
            val screenThree = backStackEntry.toRoute<Routes.ScreenThree>()
            ScreenThree(title = screenThree.title) {
                navController.navigate(Routes.ScreenFour)
            }
        }
        composable<Routes.ScreenFour> {
            ScreenFour { result ->
                // navController.popBackStack(Routes.ScreenOne(result), inclusive = false)
                navController.navigate(Routes.ScreenOne(result)) {
                    popUpTo(navController.graph.startDestinationId) {
                        inclusive = false
                    }
                    launchSingleTop = true
                }

            }

        }

    }

}