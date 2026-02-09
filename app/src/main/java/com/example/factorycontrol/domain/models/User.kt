package com.example.factorycontrol.domain.models

data class User(
    val id: String,
    val employeeNumber: String,
    val name: String,
    val role: UserRole,
    val department: String? = null
)

enum class UserRole {
    WORKER,      // Исполнитель
    MASTER,      // Мастер смены
    CHIEF,       // Начальник цеха
    SERVICE      // Сервисный инженер
}