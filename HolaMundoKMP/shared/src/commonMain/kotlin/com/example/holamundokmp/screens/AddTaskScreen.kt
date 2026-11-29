package com.example.holamundokmp.screens

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.KeyboardArrowLeft
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.KeyboardArrowDown
import androidx.compose.material.icons.filled.LocalOffer
import androidx.compose.material.icons.filled.LocationOn
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.holamundokmp.TaskRepository
import com.example.holamundokmp.defaultPlaces

private val BgDark = Color(0xFF120E1D)
private val CardDark = Color(0xFF231B38)
private val PurpleBtn = Color(0xFFA78BFA)
private val TextWhite = Color(0xFFF5F3FF)
private val TextMuted = Color(0xFFB8B0D3)

@Composable
fun AddTaskScreen(
    draftTitle: String,
    onDraftTitleChange: (String) -> Unit,
    onOpenSelectLocation: () -> Unit,
    onNavigateBack: () -> Unit
) {
    val selectedPlace by TaskRepository.selectedLocation.collectAsState()
    var placeDropdownExpanded by remember { mutableStateOf(false) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(BgDark)
            .padding(16.dp),
        verticalArrangement = Arrangement.SpaceBetween
    ) {
        Column(verticalArrangement = Arrangement.spacedBy(16.dp)) {
            // Cabecera: < Agregar tarea
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically
            ) {
                IconButton(onClick = onNavigateBack) {
                    Icon(
                        imageVector = Icons.AutoMirrored.Filled.KeyboardArrowLeft,
                        contentDescription = "Volver",
                        tint = TextWhite,
                        modifier = Modifier.size(30.dp)
                    )
                }
                Spacer(modifier = Modifier.weight(1f))
                Text(
                    text = "Agregar tarea",
                    style = MaterialTheme.typography.titleLarge.copy(fontWeight = FontWeight.Bold),
                    color = TextWhite
                )
                Spacer(modifier = Modifier.weight(1.2f))
            }

            // Campo Nombre de tarea
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .clip(RoundedCornerShape(16.dp))
                    .background(CardDark)
                    .padding(14.dp)
            ) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(
                        imageVector = Icons.Default.LocalOffer,
                        contentDescription = null,
                        tint = PurpleBtn,
                        modifier = Modifier.size(20.dp)
                    )
                    Spacer(modifier = Modifier.width(10.dp))
                    Text("Nombre de tarea", color = TextMuted, style = MaterialTheme.typography.bodyMedium)
                }
                Spacer(modifier = Modifier.height(8.dp))
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    modifier = Modifier.fillMaxWidth()
                ) {
                    TextField(
                        value = draftTitle,
                        onValueChange = onDraftTitleChange,
                        placeholder = { Text("Ej. Comprar tomates", color = TextMuted.copy(alpha = 0.6f)) },
                        singleLine = true,
                        colors = TextFieldDefaults.colors(
                            focusedContainerColor = Color.Transparent,
                            unfocusedContainerColor = Color.Transparent,
                            focusedTextColor = TextWhite,
                            unfocusedTextColor = TextWhite,
                            focusedIndicatorColor = Color.Transparent,
                            unfocusedIndicatorColor = Color.Transparent
                        ),
                        modifier = Modifier.weight(1f)
                    )
                    if (draftTitle.isNotEmpty()) {
                        IconButton(onClick = { onDraftTitleChange("") }) {
                            Icon(
                                imageVector = Icons.Default.Close,
                                contentDescription = "Limpiar",
                                tint = TextMuted
                            )
                        }
                    }
                }
            }

            // Selector Lugar
            Box {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clip(RoundedCornerShape(16.dp))
                        .background(CardDark)
                        .clickable { placeDropdownExpanded = true }
                        .padding(horizontal = 16.dp, vertical = 14.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Icon(
                            imageVector = Icons.Default.LocationOn,
                            contentDescription = null,
                            tint = PurpleBtn,
                            modifier = Modifier.size(22.dp)
                        )
                        Spacer(modifier = Modifier.width(12.dp))
                        Column {
                            Text("Lugar", color = TextMuted, style = MaterialTheme.typography.labelMedium)
                            Text(
                                text = selectedPlace.name,
                                color = TextWhite,
                                style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.SemiBold)
                            )
                        }
                    }
                    Icon(
                        imageVector = Icons.Default.KeyboardArrowDown,
                        contentDescription = null,
                        tint = PurpleBtn
                    )
                }

                DropdownMenu(
                    expanded = placeDropdownExpanded,
                    onDismissRequest = { placeDropdownExpanded = false },
                    containerColor = CardDark
                ) {
                    defaultPlaces.forEach { place ->
                        DropdownMenuItem(
                            text = { Text(place.name, color = TextWhite) },
                            onClick = {
                                TaskRepository.selectLocation(place)
                                placeDropdownExpanded = false
                            }
                        )
                    }
                }
            }

            // Vista previa del mapa (toca para elegir lugar en el mapa)
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(190.dp)
                    .clip(RoundedCornerShape(18.dp))
                    .background(Color(0xFF475547))
                    .clickable { onOpenSelectLocation() }
            ) {
                Canvas(modifier = Modifier.fillMaxSize()) {
                    val gridColor = Color(0xFF6B7E6B)
                    val stepX = size.width / 5f
                    val stepY = size.height / 4f
                    for (i in 1..4) {
                        drawLine(gridColor, Offset(stepX * i, 0f), Offset(stepX * i, size.height), strokeWidth = 10f)
                    }
                    for (j in 1..3) {
                        drawLine(gridColor, Offset(0f, stepY * j), Offset(size.width, stepY * j), strokeWidth = 10f)
                    }
                }

                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    modifier = Modifier.align(Alignment.Center)
                ) {
                    Box(
                        modifier = Modifier
                            .size(44.dp)
                            .clip(CircleShape)
                            .background(PurpleBtn),
                        contentAlignment = Alignment.Center
                    ) {
                        Icon(
                            imageVector = Icons.Default.LocationOn,
                            contentDescription = null,
                            tint = BgDark
                        )
                    }
                    Spacer(modifier = Modifier.width(8.dp))
                    Box(
                        modifier = Modifier
                            .clip(RoundedCornerShape(12.dp))
                            .background(CardDark.copy(alpha = 0.92f))
                            .padding(horizontal = 12.dp, vertical = 6.dp)
                    ) {
                        Text(
                            text = selectedPlace.name,
                            color = TextWhite,
                            fontWeight = FontWeight.SemiBold
                        )
                    }
                }
            }
        }

        // Botón Guardar tarea
        Button(
            onClick = {
                if (draftTitle.isNotBlank()) {
                    TaskRepository.addTask(draftTitle, selectedPlace.name)
                    onDraftTitleChange("")
                    onNavigateBack()
                }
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
                text = "Guardar tarea",
                style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold)
            )
        }
    }
}