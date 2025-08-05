package com.example.navigation.ui.components.example

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp

@Composable
fun FriendListScreen(
    modifier: Modifier = Modifier,
    onNavigateToProfile: () -> Unit
) {
    Column (modifier = modifier
        .fillMaxSize()
        .background(Color.Red)
        .padding(100.dp)){
        Text("Friend List Screen")
        Button(onClick = { onNavigateToProfile() }) {
            Text("Go to Profile")
        }
    }

}
