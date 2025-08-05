package com.example.navigation.ui.components.shared_element_example

import kotlinx.serialization.Serializable

@Serializable
sealed class SharedElementsRoutes {

    @Serializable
    data object ListScreen : SharedElementsRoutes()

    @Serializable
    data class DetailsScreen(
        val resId: Int,
        val text: String
    ) : SharedElementsRoutes()
}