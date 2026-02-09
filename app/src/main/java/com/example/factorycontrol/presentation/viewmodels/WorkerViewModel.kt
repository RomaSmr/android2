package com.example.factorycontrol.presentation.viewmodels

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.factorycontrol.data.models.ApiResult
import com.example.factorycontrol.data.repository.WorkerRepository
import com.example.factorycontrol.domain.models.Task
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

class WorkerViewModel(
    private val repository: WorkerRepository = WorkerRepository(),
    private val authToken: String = "" // Будем передавать после логина
) : ViewModel() {

    private val _tasks = MutableStateFlow<List<Task>>(emptyList())
    val tasks: StateFlow<List<Task>> = _tasks

    private val _isLoading = MutableStateFlow(false)
    val isLoading: StateFlow<Boolean> = _isLoading

    private val _error = MutableStateFlow<String?>(null)
    val error: StateFlow<String?> = _error

    init {
        if (authToken.isNotEmpty()) {
            loadTasks()
        }
    }

    fun loadTasks() {
        viewModelScope.launch {
            _isLoading.value = true
            _error.value = null

            when (val result = repository.getTasks(authToken)) {
                is ApiResult.Success -> {
                    _tasks.value = result.data
                }
                is ApiResult.Error -> {
                    _error.value = result.message
                    // Загружаем тестовые данные если API не доступен
                    loadMockTasks()
                }
                else -> {
                    loadMockTasks()
                }
            }

            _isLoading.value = false
        }
    }

    private fun loadMockTasks() {
        _tasks.value = listOf(
            Task(
                id = "1",
                title = "Ремонт станка #5 (тест)",
                description = "API недоступно, используем тестовые данные",
                equipment = "Станок ЧПУ-5",
                priority = com.example.factorycontrol.domain.models.Priority.HIGH,
                status = com.example.factorycontrol.domain.models.TaskStatus.IN_PROGRESS
            )
        )
    }

    fun setAuthToken(token: String) {
        // Метод для установки токена после логина
    }
}