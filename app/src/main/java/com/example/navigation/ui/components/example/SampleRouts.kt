package com.example.navigation.ui.components.example

import kotlinx.serialization.Serializable

sealed class SampleRouts {
    @Serializable
    data object FriendList : SampleRouts()

    @Serializable
    data class Profile(val profileName: String) : SampleRouts()

}
