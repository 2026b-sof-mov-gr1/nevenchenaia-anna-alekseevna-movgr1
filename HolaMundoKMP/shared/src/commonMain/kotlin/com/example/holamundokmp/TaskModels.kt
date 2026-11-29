package com.example.holamundokmp

import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

data class PlaceOption(
    val id: String,
    val name: String,
    val address: String,
    val xFraction: Float, // Posición visual en el mapa interactivo (0f..1f)
    val yFraction: Float
)

data class TaskItem(
    val id: Long,
    val title: String,
    val placeName: String,
    val isCompleted: Boolean = false,
    val completedLabel: String = "Hoy"
)

val defaultPlaces = listOf(
    PlaceOption("supermaxi", "Supermaxi", "Av. Amazonas y Colón", 0.52f, 0.48f),
    PlaceOption("universidad", "Universidad", "Campus Principal", 0.78f, 0.22f),
    PlaceOption("farmacia", "Farmacia", "Calle Bolívar y Sucre", 0.28f, 0.76f),
    PlaceOption("casa", "Casa", "Sector La Carolina", 0.34f, 0.32f)
)

object TaskRepository {
    private var nextTaskId = 10L

    private val _tasks = MutableStateFlow(
        listOf(
            TaskItem(1L, "Comprar aceite", "Supermaxi", isCompleted = false),
            TaskItem(2L, "Comprar tomates", "Supermaxi", isCompleted = false),
            TaskItem(3L, "Imprimir", "Universidad", isCompleted = false),
            TaskItem(4L, "Llamar a la farmacia", "Farmacia", isCompleted = true, completedLabel = "Vie, 3 nov."),
            TaskItem(5L, "Imprimir documentos", "Universidad", isCompleted = true, completedLabel = "Mar, 1 nov.")
        )
    )
    val tasks: StateFlow<List<TaskItem>> = _tasks.asStateFlow()

    private val _selectedLocation = MutableStateFlow(defaultPlaces.first())
    val selectedLocation: StateFlow<PlaceOption> = _selectedLocation.asStateFlow()

    fun selectLocation(place: PlaceOption) {
        _selectedLocation.value = place
    }

    fun addTask(title: String, placeName: String) {
        val cleanTitle = title.trim()
        val cleanPlace = placeName.trim().ifEmpty { "Supermaxi" }
        if (cleanTitle.isEmpty()) return

        _tasks.update { current ->
            listOf(
                TaskItem(
                    id = nextTaskId++,
                    title = cleanTitle,
                    placeName = cleanPlace,
                    isCompleted = false
                )
            ) + current
        }
    }

    fun updateTask(taskId: Long, newTitle: String, newPlaceName: String) {
        val cleanTitle = newTitle.trim()
        val cleanPlace = newPlaceName.trim().ifEmpty { "Supermaxi" }
        if (cleanTitle.isEmpty()) return

        _tasks.update { current ->
            current.map { item ->
                if (item.id == taskId) {
                    item.copy(title = cleanTitle, placeName = cleanPlace)
                } else {
                    item
                }
            }
        }
    }

    fun toggleTaskCompleted(taskId: Long) {
        _tasks.update { current ->
            current.map { item ->
                if (item.id == taskId) {
                    val nextCompleted = !item.isCompleted
                    item.copy(
                        isCompleted = nextCompleted,
                        completedLabel = if (nextCompleted) "Hoy, ahora" else ""
                    )
                } else {
                    item
                }
            }
        }
    }

    fun deleteTask(taskId: Long) {
        _tasks.update { current -> current.filterNot { it.id == taskId } }
    }
}