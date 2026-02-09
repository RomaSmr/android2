package com.example.factorycontrol.data.repository

import com.example.factorycontrol.data.api.RetrofitClient
import com.example.factorycontrol.data.models.ApiResult
import com.example.factorycontrol.domain.models.Task
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import retrofit2.HttpException
import java.io.IOException

class WorkerRepository {

    private val apiService = RetrofitClient.instance

    suspend fun getTasks(token: String): ApiResult<List<Task>> {
        return withContext(Dispatchers.IO) {
            try {
                val response = apiService.getWorkerTasks("Bearer $token")

                // Конвертируем ответ API в domain модели
                val tasks = response.map { apiTask ->
                    Task(
                        id = apiTask.id,
                        title = apiTask.title,
                        description = apiTask.description,
                        equipment = apiTask.equipment,
                        priority = convertPriority(apiTask.priority),
                        status = convertStatus(apiTask.status),
                        deadline = apiTask.deadline
                    )
                }

                ApiResult.Success(tasks)
            } catch (e: HttpException) {
                ApiResult.Error("Ошибка загрузки задач: ${e.code()}")
            } catch (e: IOException) {
                ApiResult.Error("Нет соединения с сервером")
            }
        }
    }

    private fun convertPriority(priority: String): com.example.factorycontrol.domain.models.Priority {
        return when (priority.uppercase()) {
            "HIGH", "ВЫСОКИЙ" -> com.example.factorycontrol.domain.models.Priority.HIGH
            "MEDIUM", "СРЕДНИЙ" -> com.example.factorycontrol.domain.models.Priority.MEDIUM
            "LOW", "НИЗКИЙ" -> com.example.factorycontrol.domain.models.Priority.LOW
            "CRITICAL", "КРИТИЧЕСКИЙ" -> com.example.factorycontrol.domain.models.Priority.CRITICAL
            else -> com.example.factorycontrol.domain.models.Priority.MEDIUM
        }
    }

    private fun convertStatus(status: String): com.example.factorycontrol.domain.models.TaskStatus {
        return when (status.uppercase()) {
            "NEW", "НОВАЯ" -> com.example.factorycontrol.domain.models.TaskStatus.NEW
            "IN_PROGRESS", "В РАБОТЕ" -> com.example.factorycontrol.domain.models.TaskStatus.IN_PROGRESS
            "COMPLETED", "ВЫПОЛНЕНА" -> com.example.factorycontrol.domain.models.TaskStatus.COMPLETED
            "CANCELLED", "ОТМЕНЕНА" -> com.example.factorycontrol.domain.models.TaskStatus.CANCELLED
            else -> com.example.factorycontrol.domain.models.TaskStatus.NEW
        }
    }
}