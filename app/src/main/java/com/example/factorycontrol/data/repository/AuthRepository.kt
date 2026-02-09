package com.example.factorycontrol.data.repository

import com.example.factorycontrol.data.api.RetrofitClient
import com.example.factorycontrol.data.models.ApiResult
import com.example.factorycontrol.data.models.LoginRequest
import com.example.factorycontrol.data.models.LoginResponse
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import retrofit2.HttpException
import java.io.IOException

class AuthRepository {

    private val apiService = RetrofitClient.instance

    suspend fun login(employeeNumber: String, pinCode: String): ApiResult<LoginResponse> {
        return withContext(Dispatchers.IO) {
            try {
                val request = LoginRequest(employeeNumber, pinCode)
                val response = apiService.login(request)
                ApiResult.Success(response)
            } catch (e: HttpException) {
                ApiResult.Error("Ошибка сервера: ${e.code()}")
            } catch (e: IOException) {
                ApiResult.Error("Нет соединения с сервером")
            } catch (e: Exception) {
                ApiResult.Error("Ошибка: ${e.message}")
            }
        }
    }
}