package com.example.factorycontrol.domain.models

data class Task(
    val id: String,
    val title: String,
    val description: String,
    val equipment: String,
    val priority: Priority,
    val status: TaskStatus,
    val deadline: String? = null,
    val assignedTo: String? = null
)

enum class Priority {
    LOW, MEDIUM, HIGH, CRITICAL
}

enum class TaskStatus {
    NEW, IN_PROGRESS, COMPLETED, CANCELLED
}