package com.example.holamundokmp.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Notifications
import androidx.compose.material.icons.filled.School
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material.icons.filled.ShoppingCart
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.holamundokmp.components.LocationTaskGroup
import com.example.holamundokmp.theme.DarkSurface
import com.example.holamundokmp.theme.PurpleAccent
import com.example.holamundokmp.theme.TextPrimary

@Composable
fun HomeScreen(onAddTask: () -> Unit) {
    var expandedGroup by remember { mutableStateOf("Supermaxi") }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            IconButton(onClick = {}) { Icon(Icons.Default.Notifications, contentDescription = null, tint = TextPrimary) }
            Text("Mi Asistente", fontSize = 20.sp, fontWeight = FontWeight.Bold, color = TextPrimary)
            IconButton(onClick = {}) { Icon(Icons.Default.Settings, contentDescription = null, tint = TextPrimary) }
        }

        Spacer(modifier = Modifier.height(16.dp))

        LocationTaskGroup(
            locationName = "Supermaxi",
            icon = Icons.Default.ShoppingCart,
            tasks = listOf("Comprar aceite", "Comprar tomates"),
            isExpanded = expandedGroup == "Supermaxi",
            onToggle = { expandedGroup = if (expandedGroup == "Supermaxi") "" else "Supermaxi" }
        )

        Spacer(modifier = Modifier.height(12.dp))

        LocationTaskGroup(
            locationName = "Universidad",
            icon = Icons.Default.School,
            tasks = listOf("Imprimir"),
            isExpanded = expandedGroup == "Universidad",
            onToggle = { expandedGroup = if (expandedGroup == "Universidad") "" else "Universidad" }
        )

        Spacer(modifier = Modifier.weight(1f))

        Button(
            onClick = onAddTask,
            modifier = Modifier
                .fillMaxWidth()
                .height(52.dp),
            shape = RoundedCornerShape(26.dp),
            colors = ButtonDefaults.buttonColors(containerColor = DarkSurface)
        ) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Icon(Icons.Default.Add, contentDescription = null, tint = PurpleAccent)
                Spacer(modifier = Modifier.width(8.dp))
                Text("Agregar tarea", color = TextPrimary, fontSize = 16.sp)
            }
        }
    }
}