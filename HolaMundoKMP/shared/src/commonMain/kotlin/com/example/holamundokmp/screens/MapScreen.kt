package com.example.holamundokmp.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBackIosNew
import androidx.compose.material.icons.filled.LocationOn
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.holamundokmp.theme.DarkSurface
import com.example.holamundokmp.theme.PurpleAccent
import com.example.holamundokmp.theme.TextPrimary
import com.example.holamundokmp.theme.TextSecondary

@Composable
fun MapScreen() {
    Box(modifier = Modifier.fillMaxSize()) {
        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(Color(0xFF1E272C)),
            contentAlignment = Alignment.Center
        ) {
            Text("Simulación de Mapa GPS", color = TextSecondary)
            Icon(Icons.Default.LocationOn, contentDescription = null, tint = PurpleAccent, modifier = Modifier.offset(y = (-50).dp, x = 40.dp))
            Icon(Icons.Default.LocationOn, contentDescription = null, tint = PurpleAccent, modifier = Modifier.offset(y = 20.dp, x = (-30).dp))
        }

        Column(modifier = Modifier.padding(16.dp)) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                IconButton(onClick = {}) { Icon(Icons.Default.ArrowBackIosNew, contentDescription = null, tint = TextPrimary) }
                Text("Seleccionar lugar", fontSize = 18.sp, fontWeight = FontWeight.Bold, color = TextPrimary)
            }

            Spacer(modifier = Modifier.height(8.dp))

            OutlinedTextField(
                value = "",
                onValueChange = {},
                placeholder = { Text("Buscar lugar...") },
                leadingIcon = { Icon(Icons.Default.Search, contentDescription = null) },
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(24.dp),
                colors = OutlinedTextFieldDefaults.colors(unfocusedContainerColor = DarkSurface)
            )
        }

        Button(
            onClick = {},
            modifier = Modifier
                .align(Alignment.BottomCenter)
                .padding(16.dp)
                .fillMaxWidth()
                .height(50.dp),
            colors = ButtonDefaults.buttonColors(containerColor = PurpleAccent),
            shape = RoundedCornerShape(25.dp)
        ) {
            Text("Seleccionar aquí", fontSize = 16.sp, color = Color.White)
        }
    }
}