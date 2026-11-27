package com.example.holamundokmp.screens

import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBackIosNew
import androidx.compose.material.icons.filled.DarkMode
import androidx.compose.material.icons.filled.LocationOn
import androidx.compose.material.icons.filled.MusicNote
import androidx.compose.material.icons.filled.Notifications
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.holamundokmp.theme.PurpleAccent
import com.example.holamundokmp.theme.TextPrimary

@Composable
fun SettingsScreen() {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            IconButton(onClick = {}) { Icon(Icons.Default.ArrowBackIosNew, contentDescription = null, tint = TextPrimary) }
            Text("Ajustes", fontSize = 20.sp, fontWeight = FontWeight.Bold, color = TextPrimary)
        }

        Spacer(modifier = Modifier.height(24.dp))

        SettingSwitchItem(title = "Ubicación precisa", icon = Icons.Default.LocationOn, checked = true)
        SettingSwitchItem(title = "Notificaciones", icon = Icons.Default.Notifications, checked = true)
        SettingSwitchItem(title = "Sonido de notificación", icon = Icons.Default.MusicNote, checked = true)
        SettingSwitchItem(title = "Modo oscuro", icon = Icons.Default.DarkMode, checked = true)
    }
}

@Composable
fun SettingSwitchItem(title: String, icon: ImageVector, checked: Boolean) {
    var isChecked by remember { mutableStateOf(checked) }
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 12.dp),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            Icon(icon, contentDescription = null, tint = TextPrimary)
            Spacer(modifier = Modifier.width(16.dp))
            Text(title, color = TextPrimary, fontSize = 16.sp)
        }
        Switch(
            checked = isChecked,
            onCheckedChange = { isChecked = it },
            colors = SwitchDefaults.colors(checkedThumbColor = Color.White, checkedTrackColor = PurpleAccent)
        )
    }
}