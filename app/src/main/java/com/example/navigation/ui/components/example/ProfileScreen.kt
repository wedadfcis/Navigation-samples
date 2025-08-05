package com.example.navigation.ui.components.example

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun ProfileScreen(
    modifier: Modifier = Modifier,
    profileName: String,
    onNavigateToFriendsList: () -> Unit,
) {
    Column(modifier = modifier.padding(100.dp)) {
        Text(text = "Profile Name is ${profileName}")
        Button(onClick = {
            onNavigateToFriendsList()
        }) {
            Text(text = "Go To friends list")
        }
    }
}