package com.example.factorycontrol.data.api

import com.example.factorycontrol.data.models.ApiResponse
import com.example.factorycontrol.data.models.LoginRequest
import com.example.factorycontrol.data.models.LoginResponse
import retrofit2.http.Body
import retrofit2.http.GET
import retrofit2.http.Header
import retrofit2.http.POST
import retrofit2.http.Path

interface ApiService {

    // Авторизация
    @POST("api/auth/login/")
    suspend fun login(@Body request: LoginRequest): LoginResponse

    // Получение задач для исполнителя
    @GET("api/worker/tasks/")
    suspend fun getWorkerTasks(@Header("Authorization") token: String): List<TaskResponse>

    // Отправка проблемы
    @POST("api/issues/report/")
    suspend fun reportIssue(
        @Header("Authorization") token: String,
        @Body issue: IssueRequest
    ): ApiResponse<IssueResponse>

    // Получение оборудования по QR
    @GET("api/equipment/{id}/")
    suspend fun getEquipmentById(
        @Header("Authorization") token: String,
        @Path("id") equipmentId: String
    ): EquipmentResponse
}

// Временные модели для теста
data class TaskResponse(
    val id: String,
    val title: String,
    val description: String,
    val equipment: String,
    val priority: String,
    val status: String,
    val deadline: String?
)

data class IssueRequest(
    val equipment_id: String,
    val description: String,
    val priority: String
)

data class IssueResponse(
    val id: String,
    val message: String
)

data class EquipmentResponse(
    val id: String,
    val name: String,
    val type: String,
    val location: String,
    val status: String
)