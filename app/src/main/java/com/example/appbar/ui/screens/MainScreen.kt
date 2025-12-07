package com.example.appbar.ui.screens

import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.NavController
import com.example.appbar.ui.components.MainTopBar


@Composable
fun MainScreen(navController: NavController) {
    Scaffold(
        topBar = {
            MainTopBar("My app", navController)
        },
    ) { innerPadding ->
        Text(text = "Home screen", modifier = Modifier.padding(innerPadding))
    }
}