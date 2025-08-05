package com.example.navigation.ui.components

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import kotlinx.coroutines.delay

@Composable
fun ScreenFour(
    modifier: Modifier = Modifier,
    onNavigateUp: (String) -> Unit
) {
    LaunchedEffect(Unit) {
        delay(3000)
        val randomNumber = (0..100).random()
        onNavigateUp(randomNumber.toString())
    }
    Box(
        modifier = modifier.fillMaxSize(),
        contentAlignment = Alignment.Center
    ) {
        CircularProgressIndicator()
    }

}