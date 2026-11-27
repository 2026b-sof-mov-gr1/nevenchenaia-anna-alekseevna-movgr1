package com.example.holamundokmp

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import com.example.holamundokmp.components.BottomNavBar
import com.example.holamundokmp.screens.*
import com.example.holamundokmp.theme.*

enum class Screen { HOME, MAP, HISTORY, SETTINGS, ADD_TASK }

@Composable
fun App() {
    MaterialTheme(
        colorScheme = darkColorScheme(
            background = DarkBackground,
            surface = DarkSurface,
            primary = PurpleAccent
        )
    ) {
        var currentScreen by remember { mutableStateOf(Screen.HOME) }

        Scaffold(
            bottomBar = {
                if (currentScreen != Screen.ADD_TASK) {
                    BottomNavBar(currentScreen) { currentScreen = it }
                }
            },
            containerColor = DarkBackground
        ) { innerPadding ->
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(innerPadding)
            ) {
                when (currentScreen) {
                    Screen.HOME -> HomeScreen(onAddTask = { currentScreen = Screen.ADD_TASK })
                    Screen.MAP -> MapScreen()
                    Screen.HISTORY -> HistoryScreen()
                    Screen.SETTINGS -> SettingsScreen()
                    Screen.ADD_TASK -> AddTaskScreen(onBack = { currentScreen = Screen.HOME })
                }
            }
        }
    }
}