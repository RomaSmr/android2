package com.example.factorycontrol.presentation.screens.auth

import android.content.Intent
import android.os.Bundle
import android.widget.Toast
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import com.example.factorycontrol.databinding.ActivityLoginBinding
import com.example.factorycontrol.presentation.screens.worker.WorkerTasksActivity
import com.example.factorycontrol.presentation.viewmodels.AuthViewModel
import kotlinx.coroutines.launch

class LoginActivity : AppCompatActivity() {

    private lateinit var binding: ActivityLoginBinding
    private val viewModel: AuthViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityLoginBinding.inflate(layoutInflater)
        setContentView(binding.root)

        setupObservers()
        setupClickListeners()
    }

    private fun setupObservers() {
        lifecycleScope.launch {
            viewModel.loginState.collect { state ->
                when (state) {
                    is AuthViewModel.LoginState.Idle -> {
                        // Ничего не делаем
                    }
                    is AuthViewModel.LoginState.Loading -> {
                        binding.btnLogin.text = "ЗАГРУЗКА..."
                        binding.btnLogin.isEnabled = false
                    }
                    is AuthViewModel.LoginState.Success -> {
                        binding.btnLogin.text = "ВОЙТИ"
                        binding.btnLogin.isEnabled = true
                        onLoginSuccess(state.userRole)
                    }
                    is AuthViewModel.LoginState.Error -> {
                        binding.btnLogin.text = "ВОЙТИ"
                        binding.btnLogin.isEnabled = true
                        Toast.makeText(this@LoginActivity, state.message, Toast.LENGTH_SHORT).show()
                    }
                }
            }
        }
    }

    private fun setupClickListeners() {
        binding.btnLogin.setOnClickListener {
            val employeeNumber = binding.etEmployeeNumber.text.toString().trim()
            val pinCode = binding.etPinCode.text.toString().trim()

            if (validateInput(employeeNumber, pinCode)) {
                viewModel.login(employeeNumber, pinCode)
            }
        }
    }

    private fun validateInput(employeeNumber: String, pinCode: String): Boolean {
        if (employeeNumber.isEmpty()) {
            Toast.makeText(this, "Введите табельный номер", Toast.LENGTH_SHORT).show()
            return false
        }

        if (pinCode.isEmpty()) {
            Toast.makeText(this, "Введите PIN-код", Toast.LENGTH_SHORT).show()
            return false
        }

        if (pinCode.length < 4) {
            Toast.makeText(this, "PIN-код должен быть не менее 4 цифр", Toast.LENGTH_SHORT).show()
            return false
        }

        return true
    }

    private fun onLoginSuccess(userRole: String) {
        Toast.makeText(this, "Вход выполнен успешно", Toast.LENGTH_SHORT).show()

        // Пока всех переводим на экран исполнителя
        // Позже будет навигация по ролям
        startActivity(Intent(this, WorkerTasksActivity::class.java))
        finish()
    }
}