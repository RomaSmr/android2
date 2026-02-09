package com.example.factorycontrol.data.models

import com.google.gson.annotations.SerializedName

data class LoginRequest(
    @SerializedName("employee_number")
    val employeeNumber: String,

    @SerializedName("pin_code")
    val pinCode: String
)

data class LoginResponse(
    @SerializedName("token")
    val token: String,

    @SerializedName("user_id")
    val userId: String,

    @SerializedName("name")
    val name: String,

    @SerializedName("role")
    val role: String,

    @SerializedName("department")
    val department: String? = null
)

// Обертка для ответов API
sealed class ApiResult<out T> {
    data class Success<out T>(val data: T) : ApiResult<T>()
    data class Error(val message: String) : ApiResult<Nothing>()
    object Loading : ApiResult<Nothing>()
}