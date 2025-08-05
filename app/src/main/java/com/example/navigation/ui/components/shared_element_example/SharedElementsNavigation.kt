package com.example.navigation.ui.components.shared_element_example

import androidx.compose.animation.ExperimentalSharedTransitionApi
import androidx.compose.animation.SharedTransitionLayout
import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.toRoute

@OptIn(ExperimentalSharedTransitionApi::class)
@Composable
fun SharedElementsNavigation() {

    val navController = rememberNavController()
    SharedTransitionLayout {
        NavHost(navController = navController, startDestination = SharedElementsRoutes.ListScreen) {

            composable<SharedElementsRoutes.ListScreen> {
                ListScreen(
                    animatedVisibilityScope = this,
                    onItemClick =
                    { resId, text ->
                        navController.navigate(SharedElementsRoutes.DetailsScreen(resId, text))

                    })
            }
            composable<SharedElementsRoutes.DetailsScreen> { backStackEntry ->
                val args = backStackEntry.toRoute<SharedElementsRoutes.DetailsScreen>()
                DetailsScreen(resId = args.resId, text = args.text,
                    animatedVisibilityScope = this)
            }


        }
    }

}