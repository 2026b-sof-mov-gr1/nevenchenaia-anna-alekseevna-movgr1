package com.example.holamundokmp.components

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.History
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.LocationOn
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import com.example.holamundokmp.Screen
import com.example.holamundokmp.theme.DarkSurface
import com.example.holamundokmp.theme.TextPrimary

@Composable
fun BottomNavBar(currentScreen: Screen, onSelectScreen: (Screen) -> Unit) {
    NavigationBar(
        containerColor = DarkSurface,
        contentColor = TextPrimary
    ) {
        NavigationBarItem(
            selected = currentScreen == Screen.HOME,
            onClick = { onSelectScreen(Screen.HOME) },
            icon = { Icon(Icons.Default.Home, contentDescription = "Inicio") },
            label = { Text("Inicio") }
        )
        NavigationBarItem(
            selected = currentScreen == Screen.MAP,
            onClick = { onSelectScreen(Screen.MAP) },
            icon = { Icon(Icons.Default.LocationOn, contentDescription = "Mapa") },
            label = { Text("Mapa") }
        )
        NavigationBarItem(
            selected = currentScreen == Screen.HISTORY,
            onClick = { onSelectScreen(Screen.HISTORY) },
            icon = { Icon(Icons.Default.History, contentDescription = "Historial") },
            label = { Text("Historial") }
        )
        NavigationBarItem(
            selected = currentScreen == Screen.SETTINGS,
            onClick = { onSelectScreen(Screen.SETTINGS) },
            icon = { Icon(Icons.Default.Settings, contentDescription = "Ajustes") },
            label = { Text("Ajustes") }
        )
    }
}