package com.example.navigation.ui.navigation

import kotlinx.serialization.Serializable

@Serializable
sealed class Routes {
    @Serializable
    data class ScreenOne(val randomString: String? = null) : Routes()

    @Serializable
    data class ScreenTwo(val name: String, val surname: String) : Routes()

    @Serializable
    data class ScreenThree(val title: String) : Routes()

    @Serializable
    data object ScreenFour : Routes()

}