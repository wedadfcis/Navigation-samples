package com.example.navigation.ui.components.example

import androidx.compose.animation.AnimatedContentTransitionScope
import androidx.compose.animation.core.tween
import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.toRoute
import com.example.navigation.ui.navigation.Routes
import com.example.navigation.ui.navigation.slideInToStart
import com.example.navigation.ui.navigation.slideOutToEnd
import com.example.navigation.ui.navigation.slideOutToStart

@Composable
fun ProfileNavigation() {

    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = SampleRouts.Profile("wedad")
    ) {
        composable<SampleRouts.Profile>(
            enterTransition = ::slideInToStart,
            exitTransition = ::slideOutToEnd,
            popEnterTransition = ::slideInToStart,
            popExitTransition = ::slideOutToEnd
        ) { backStackEntry ->
            val profileScreen: SampleRouts.Profile = backStackEntry.toRoute<SampleRouts.Profile>()
            ProfileScreen(profileName = profileScreen.profileName) {
                navController.navigate(SampleRouts.FriendList)
            }
        }

        composable<SampleRouts.FriendList>(
            enterTransition = ::slideInToStart,
            exitTransition = ::slideOutToEnd,
            popEnterTransition = ::slideInToStart,
            popExitTransition = ::slideOutToEnd
        ) {
            FriendListScreen {
                navController.popBackStack()
            }
        }
    }


}