package com.example.navigation.ui.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun ScreenOne(
    modifier: Modifier = Modifier,
    result: String? = null,
    navigateTo: (String, String) -> Unit
) {
    Column(
        verticalArrangement = Arrangement.spacedBy(16.dp, Alignment.CenterVertically),
        horizontalAlignment = Alignment.CenterHorizontally,
        modifier = modifier.fillMaxSize()
    ) {
        Text(text = "Screen One")
        if (result!=null)
            Text(text = "Result is $result")
        Button(onClick = {
            navigateTo("wedad", "Abdelkareem")
        }) {
            Text(text = "Go To Screen Two")
        }

    }

}