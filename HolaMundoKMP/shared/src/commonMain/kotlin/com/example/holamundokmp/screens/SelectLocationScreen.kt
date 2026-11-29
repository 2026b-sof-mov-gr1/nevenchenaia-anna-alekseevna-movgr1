package com.example.holamundokmp.screens

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.gestures.detectTapGestures
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.KeyboardArrowLeft
import androidx.compose.material.icons.filled.LocationOn
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.holamundokmp.PlaceOption
import com.example.holamundokmp.TaskRepository
import com.example.holamundokmp.defaultPlaces

private val BgDark = Color(0xFF120E1D)
private val CardDark = Color(0xFF231B38)
private val PurpleBtn = Color(0xFFA78BFA)
private val TextWhite = Color(0xFFF5F3FF)
private val TextMuted = Color(0xFFB8B0D3)

@Composable
fun SelectLocationScreen(
    onConfirmLocation: (PlaceOption) -> Unit,
    onBack: () -> Unit
) {
    var searchQuery by remember { mutableStateOf("") }
    val currentSelected by TaskRepository.selectedLocation.collectAsState()
    var pickedPlace by remember { mutableStateOf(currentSelected) }

    val filteredPlaces = remember(searchQuery) {
        if (searchQuery.isBlank()) defaultPlaces
        else defaultPlaces.filter { it.name.contains(searchQuery, ignoreCase = true) }
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(BgDark)
            .padding(16.dp),
        verticalArrangement = Arrangement.SpaceBetween
    ) {
        Column(verticalArrangement = Arrangement.spacedBy(14.dp)) {
            // Cabecera: < Seleccionar lugar
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically
            ) {
                IconButton(onClick = onBack) {
                    Icon(
                        imageVector = Icons.AutoMirrored.Filled.KeyboardArrowLeft,
                        contentDescription = "Volver",
                        tint = TextWhite,
                        modifier = Modifier.size(30.dp)
                    )
                }
                Spacer(modifier = Modifier.weight(1f))
                Text(
                    text = "Seleccionar lugar",
                    style = MaterialTheme.typography.titleLarge.copy(fontWeight = FontWeight.Bold),
                    color = TextWhite
                )
                Spacer(modifier = Modifier.weight(1.2f))
            }

            // Buscador
            OutlinedTextField(
                value = searchQuery,
                onValueChange = { query ->
                    searchQuery = query
                    val match = defaultPlaces.firstOrNull { it.name.contains(query, ignoreCase = true) }
                    if (match != null && query.isNotBlank()) pickedPlace = match
                },
                leadingIcon = {
                    Icon(imageVector = Icons.Default.Search, contentDescription = null, tint = TextMuted)
                },
                placeholder = { Text("Buscar lugar...", color = TextMuted) },
                singleLine = true,
                shape = RoundedCornerShape(16.dp),
                colors = OutlinedTextFieldDefaults.colors(
                    focusedContainerColor = CardDark,
                    unfocusedContainerColor = CardDark,
                    focusedTextColor = TextWhite,
                    unfocusedTextColor = TextWhite,
                    focusedBorderColor = PurpleBtn,
                    unfocusedBorderColor = Color.Transparent
                ),
                modifier = Modifier.fillMaxWidth()
            )

            // Mapa interactivo con marcadores
            BoxWithConstraints(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(410.dp)
                    .clip(RoundedCornerShape(20.dp))
                    .background(Color(0xFF475547))
                    .pointerInput(Unit) {
                        detectTapGestures { offset ->
                            val fx = (offset.x / size.width.toFloat()).coerceIn(0.15f, 0.85f)
                            val fy = (offset.y / size.height.toFloat()).coerceIn(0.15f, 0.85f)
                            pickedPlace = PlaceOption(
                                id = "custom_${fx}_${fy}",
                                name = if (searchQuery.isNotBlank()) searchQuery.trim() else "Ubicación seleccionada",
                                address = "Punto en mapa",
                                xFraction = fx,
                                yFraction = fy
                            )
                        }
                    }
            ) {
                val widthDp = maxWidth
                val heightDp = maxHeight

                Canvas(modifier = Modifier.fillMaxSize()) {
                    val gridColor = Color(0xFF6B7E6B)
                    for (i in 1..5) {
                        val x = (size.width / 6f) * i
                        drawLine(gridColor, Offset(x, 0f), Offset(x, size.height), strokeWidth = 12f)
                    }
                    for (j in 1..4) {
                        val y = (size.height / 5f) * j
                        drawLine(gridColor, Offset(0f, y), Offset(size.width, y), strokeWidth = 12f)
                    }
                }

                filteredPlaces.forEach { place ->
                    val isSelected = pickedPlace.name.equals(place.name, ignoreCase = true)
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        modifier = Modifier
                            .offset(
                                x = widthDp * place.xFraction - 24.dp,
                                y = heightDp * place.yFraction - 24.dp
                            )
                            .clickable { pickedPlace = place }
                    ) {
                        Box(
                            modifier = Modifier
                                .size(if (isSelected) 48.dp else 36.dp)
                                .clip(CircleShape)
                                .background(if (isSelected) PurpleBtn else Color(0xFF3A2B63)),
                            contentAlignment = Alignment.Center
                        ) {
                            Icon(
                                imageVector = Icons.Default.LocationOn,
                                contentDescription = place.name,
                                tint = if (isSelected) BgDark else TextWhite
                            )
                        }
                        Spacer(modifier = Modifier.width(6.dp))
                        Box(
                            modifier = Modifier
                                .clip(RoundedCornerShape(10.dp))
                                .background(CardDark.copy(alpha = 0.92f))
                                .padding(horizontal = 10.dp, vertical = 4.dp)
                        ) {
                            Text(
                                text = place.name,
                                color = TextWhite,
                                fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Normal,
                                style = MaterialTheme.typography.bodyMedium
                            )
                        }
                    }
                }
            }
        }

        Button(
            onClick = {
                TaskRepository.selectLocation(pickedPlace)
                onConfirmLocation(pickedPlace)
            },
            shape = RoundedCornerShape(18.dp),
            colors = ButtonDefaults.buttonColors(
                containerColor = PurpleBtn,
                contentColor = BgDark
            ),
            modifier = Modifier
                .fillMaxWidth()
                .height(54.dp)
        ) {
            Text(
                text = "Seleccionar aquí",
                style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold)
            )
        }
    }
}