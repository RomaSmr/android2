package com.example.factorycontrol.presentation.viewmodels

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.factorycontrol.data.models.ApiResult
import com.example.factorycontrol.data.repository.AuthRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

class AuthViewModel(
    private val repository: AuthRepository = AuthRepository()
) : ViewModel() {

    private val _loginState = MutableStateFlow<LoginState>(LoginState.Idle)
    val loginState: StateFlow<LoginState> = _loginState

    fun login(employeeNumber: String, pinCode: String) {
        viewModelScope.launch {
            _loginState.value = LoginState.Loading

            when (val result = repository.login(employeeNumber, pinCode)) {
                is ApiResult.Success -> {
                    _loginState.value = LoginState.Success(
                        token = result.data.token,
                        userRole = result.data.role,
                        userName = result.data.name
                    )
                }
                is ApiResult.Error -> {
                    _loginState.value = LoginState.Error(result.message)
                }
                else -> {
                    _loginState.value = LoginState.Error("Неизвестная ошибка")
                }
            }
        }
    }

    sealed class LoginState {
        object Idle : LoginState()
        object Loading : LoginState()
        data class Success(
            val token: String,
            val userRole: String,
            val userName: String
        ) : LoginState()
        data class Error(val message: String) : LoginState()
    }
}