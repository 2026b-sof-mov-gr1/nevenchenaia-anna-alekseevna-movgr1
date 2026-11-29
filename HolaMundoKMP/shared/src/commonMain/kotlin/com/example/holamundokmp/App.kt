package com.example.holamundokmp

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import com.example.holamundokmp.components.BottomNavBar
import com.example.holamundokmp.screens.*
import com.example.holamundokmp.theme.DarkBackground
import com.example.holamundokmp.theme.DarkSurface
import com.example.holamundokmp.theme.TextPrimary

enum class Screen {
    HOME,
    MAP,
    HISTORY,
    SETTINGS,
    ADD_TASK,
    SELECT_LOCATION
}

@Composable
fun App() {
    var currentScreen by remember { mutableStateOf(Screen.HOME) }
    var draftTaskTitle by remember { mutableStateOf("") }

    MaterialTheme(
        colorScheme = MaterialTheme.colorScheme.copy(
            background = DarkBackground,
            surface = DarkSurface,
            onBackground = TextPrimary,
            onSurface = TextPrimary
        )
    ) {
        Scaffold(
            containerColor = DarkBackground,
            bottomBar = {
                if (currentScreen != Screen.ADD_TASK && currentScreen != Screen.SELECT_LOCATION) {
                    BottomNavBar(
                        currentScreen = currentScreen,
                        onSelectScreen = { selected -> currentScreen = selected }
                    )
                }
            }
        ) { innerPadding ->
            Box(modifier = Modifier.padding(innerPadding)) {
                when (currentScreen) {
                    Screen.HOME -> HomeScreen(
                        onAddTaskClick = { currentScreen = Screen.ADD_TASK },
                        onSettingsClick = { currentScreen = Screen.SETTINGS }
                    )

                    Screen.ADD_TASK -> AddTaskScreen(
                        draftTitle = draftTaskTitle,
                        onDraftTitleChange = { draftTaskTitle = it },
                        onOpenSelectLocation = { currentScreen = Screen.SELECT_LOCATION },
                        onNavigateBack = { currentScreen = Screen.HOME }
                    )

                    Screen.SELECT_LOCATION -> SelectLocationScreen(
                        onConfirmLocation = { currentScreen = Screen.ADD_TASK },
                        onBack = { currentScreen = Screen.ADD_TASK }
                    )

                    Screen.MAP -> MapScreen()

                    Screen.HISTORY -> HistoryScreen()

                    Screen.SETTINGS -> SettingsScreen()
                }
            }
        }
    }
}