package com.example.holamundokmp.screens

import androidx.compose.foundation.ExperimentalFoundationApi
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.combinedClickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material.icons.outlined.Notifications
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.unit.dp
import com.example.holamundokmp.TaskItem
import com.example.holamundokmp.TaskRepository

private val BgDark = Color(0xFF120E1D)
private val CardDark = Color(0xFF231B38)
private val PurpleAccent = Color(0xFF9F7AEA)
private val TextWhite = Color(0xFFF5F3FF)
private val TextMuted = Color(0xFFB8B0D3)

@OptIn(ExperimentalFoundationApi::class)
@Composable
fun HomeScreen(
    onAddTaskClick: () -> Unit,
    onSettingsClick: () -> Unit
) {
    val allTasks by TaskRepository.tasks.collectAsState()
    var searchQuery by remember { mutableStateOf("") }

    val filteredActiveTasks = remember(allTasks, searchQuery) {
        val query = searchQuery.trim()
        allTasks
            .filter { !it.isCompleted }
            .filter { task ->
                query.isEmpty() ||
                        task.title.contains(query, ignoreCase = true) ||
                        task.placeName.contains(query, ignoreCase = true)
            }
    }

    val grouped = remember(filteredActiveTasks) {
        filteredActiveTasks.groupBy { it.placeName }.toList()
    }

    val expandedMap = remember { mutableStateMapOf<String, Boolean>() }
    var taskForOptions by remember { mutableStateOf<TaskItem?>(null) }
    var taskToEdit by remember { mutableStateOf<TaskItem?>(null) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(BgDark)
            .padding(horizontal = 16.dp, vertical = 12.dp)
    ) {
        // Barra superior: Campana - Mi Asistente - Ajustes
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(vertical = 8.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            IconButton(onClick = {}) {
                Icon(
                    imageVector = Icons.Outlined.Notifications,
                    contentDescription = "Alertas",
                    tint = TextWhite
                )
            }
            Text(
                text = "Mi Asistente",
                style = MaterialTheme.typography.titleLarge.copy(fontWeight = FontWeight.Bold),
                color = TextWhite
            )
            IconButton(onClick = onSettingsClick) {
                Icon(
                    imageVector = Icons.Default.Settings,
                    contentDescription = "Ajustes",
                    tint = TextWhite
                )
            }
        }

        // Buscador de tareas o lugares
        OutlinedTextField(
            value = searchQuery,
            onValueChange = { searchQuery = it },
            singleLine = true,
            placeholder = {
                Text(
                    text = "Buscar tarea o lugar...",
                    color = TextMuted
                )
            },
            leadingIcon = {
                Icon(
                    imageVector = Icons.Default.Search,
                    contentDescription = "Buscar",
                    tint = TextMuted
                )
            },
            trailingIcon = {
                if (searchQuery.isNotEmpty()) {
                    IconButton(onClick = { searchQuery = "" }) {
                        Icon(
                            imageVector = Icons.Default.Close,
                            contentDescription = "Limpiar búsqueda",
                            tint = TextMuted
                        )
                    }
                }
            },
            shape = RoundedCornerShape(16.dp),
            colors = OutlinedTextFieldDefaults.colors(
                focusedContainerColor = CardDark,
                unfocusedContainerColor = CardDark,
                focusedTextColor = TextWhite,
                unfocusedTextColor = TextWhite,
                focusedBorderColor = PurpleAccent,
                unfocusedBorderColor = Color.Transparent,
                cursorColor = PurpleAccent
            ),
            modifier = Modifier
                .fillMaxWidth()
                .padding(vertical = 6.dp)
        )

        Spacer(modifier = Modifier.height(8.dp))

        if (grouped.isEmpty()) {
            Box(
                modifier = Modifier
                    .weight(1f)
                    .fillMaxWidth(),
                contentAlignment = Alignment.Center
            ) {
                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    Text(
                        text = if (searchQuery.isBlank()) {
                            "No tienes tareas pendientes"
                        } else {
                            "No se encontraron tareas para \"$searchQuery\""
                        },
                        color = TextMuted,
                        style = MaterialTheme.typography.bodyLarge
                    )
                    if (searchQuery.isNotBlank()) {
                        Spacer(modifier = Modifier.height(8.dp))
                        TextButton(onClick = { searchQuery = "" }) {
                            Text("Limpiar filtro", color = PurpleAccent)
                        }
                    }
                }
            }
        } else {
            LazyColumn(
                modifier = Modifier.weight(1f),
                verticalArrangement = Arrangement.spacedBy(14.dp),
                contentPadding = PaddingValues(bottom = 12.dp)
            ) {
                items(grouped, key = { it.first }) { (placeName, placeTasks) ->
                    // Si hay búsqueda activa, expandimos el grupo automáticamente para ver los resultados
                    val isExpanded = if (searchQuery.isNotBlank()) {
                        true
                    } else {
                        expandedMap[placeName] ?: true
                    }

                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .clip(RoundedCornerShape(18.dp))
                            .background(CardDark)
                            .padding(14.dp)
                    ) {
                        // Cabecera del lugar
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .clickable { expandedMap[placeName] = !isExpanded },
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.SpaceBetween
                        ) {
                            Row(verticalAlignment = Alignment.CenterVertically) {
                                Icon(
                                    imageVector = if (placeName.contains("Univ", true)) Icons.Default.School else Icons.Default.LocationOn,
                                    contentDescription = null,
                                    tint = TextWhite,
                                    modifier = Modifier.size(22.dp)
                                )
                                Spacer(modifier = Modifier.width(12.dp))
                                Text(
                                    text = placeName,
                                    style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.SemiBold),
                                    color = TextWhite
                                )
                            }
                            Icon(
                                imageVector = if (isExpanded) Icons.Default.KeyboardArrowUp else Icons.Default.KeyboardArrowDown,
                                contentDescription = null,
                                tint = TextMuted
                            )
                        }

                        if (isExpanded) {
                            Spacer(modifier = Modifier.height(12.dp))
                            placeTasks.forEach { task ->
                                Row(
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .clip(RoundedCornerShape(12.dp))
                                        .combinedClickable(
                                            onClick = { TaskRepository.toggleTaskCompleted(task.id) },
                                            onLongClick = { taskForOptions = task }
                                        )
                                        .padding(vertical = 8.dp, horizontal = 4.dp),
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    Icon(
                                        imageVector = if (placeName.contains("Super", true)) Icons.Default.ShoppingCart else Icons.Default.Print,
                                        contentDescription = null,
                                        tint = TextMuted,
                                        modifier = Modifier.size(20.dp)
                                    )
                                    Spacer(modifier = Modifier.width(12.dp))
                                    Text(
                                        text = task.title,
                                        style = MaterialTheme.typography.bodyLarge,
                                        color = if (task.isCompleted) TextMuted else TextWhite,
                                        textDecoration = if (task.isCompleted) TextDecoration.LineThrough else TextDecoration.None,
                                        modifier = Modifier.weight(1f)
                                    )
                                    Box(
                                        modifier = Modifier
                                            .size(26.dp)
                                            .clip(CircleShape)
                                            .background(if (task.isCompleted) PurpleAccent else Color.Transparent)
                                            .border(2.dp, TextMuted, CircleShape)
                                            .clickable { TaskRepository.toggleTaskCompleted(task.id) },
                                        contentAlignment = Alignment.Center
                                    ) {
                                        if (task.isCompleted) {
                                            Icon(
                                                imageVector = Icons.Default.Check,
                                                contentDescription = "Hecho",
                                                tint = BgDark,
                                                modifier = Modifier.size(16.dp)
                                            )
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }

        // Botón + Agregar tarea
        Button(
            onClick = onAddTaskClick,
            shape = RoundedCornerShape(16.dp),
            colors = ButtonDefaults.buttonColors(
                containerColor = Color(0xFF3A2B63),
                contentColor = TextWhite
            ),
            modifier = Modifier
                .fillMaxWidth()
                .height(54.dp)
        ) {
            Icon(imageVector = Icons.Default.Add, contentDescription = null)
            Spacer(modifier = Modifier.width(8.dp))
            Text(
                text = "Agregar tarea",
                style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.SemiBold)
            )
        }
    }

    // Diálogo al mantener presionada una tarea: Editar o Eliminar
    taskForOptions?.let { selectedTask ->
        AlertDialog(
            onDismissRequest = { taskForOptions = null },
            containerColor = CardDark,
            titleContentColor = TextWhite,
            textContentColor = TextMuted,
            title = { Text(selectedTask.title) },
            text = { Text("¿Qué deseas hacer con esta tarea?") },
            confirmButton = {
                TextButton(
                    onClick = {
                        taskToEdit = selectedTask
                        taskForOptions = null
                    }
                ) {
                    Text("Editar", color = PurpleAccent, fontWeight = FontWeight.Bold)
                }
            },
            dismissButton = {
                TextButton(
                    onClick = {
                        TaskRepository.deleteTask(selectedTask.id)
                        taskForOptions = null
                    }
                ) {
                    Text("Eliminar", color = Color(0xFFFF6B8B), fontWeight = FontWeight.Bold)
                }
            }
        )
    }

    // Diálogo para editar tarea existente
    taskToEdit?.let { editingTask ->
        var editTitle by remember(editingTask.id) { mutableStateOf(editingTask.title) }
        var editPlace by remember(editingTask.id) { mutableStateOf(editingTask.placeName) }

        AlertDialog(
            onDismissRequest = { taskToEdit = null },
            containerColor = CardDark,
            titleContentColor = TextWhite,
            title = { Text("Editar tarea") },
            text = {
                Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                    OutlinedTextField(
                        value = editTitle,
                        onValueChange = { editTitle = it },
                        label = { Text("Nombre de tarea") },
                        singleLine = true
                    )
                    OutlinedTextField(
                        value = editPlace,
                        onValueChange = { editPlace = it },
                        label = { Text("Lugar") },
                        singleLine = true
                    )
                }
            },
            confirmButton = {
                TextButton(
                    onClick = {
                        TaskRepository.updateTask(editingTask.id, editTitle, editPlace)
                        taskToEdit = null
                    }
                ) {
                    Text("Guardar", color = PurpleAccent, fontWeight = FontWeight.Bold)
                }
            },
            dismissButton = {
                TextButton(onClick = { taskToEdit = null }) {
                    Text("Cancelar", color = TextMuted)
                }
            }
        )
    }
}