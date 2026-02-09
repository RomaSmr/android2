package com.example.factorycontrol.presentation.screens.worker

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.factorycontrol.R
import com.example.factorycontrol.databinding.ActivityWorkerTasksBinding
import com.example.factorycontrol.domain.models.Priority
import com.example.factorycontrol.domain.models.Task
import com.example.factorycontrol.domain.models.TaskStatus

class WorkerTasksActivity : AppCompatActivity() {

    private lateinit var binding: ActivityWorkerTasksBinding
    private val tasksAdapter = TasksAdapter()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityWorkerTasksBinding.inflate(layoutInflater)
        setContentView(binding.root)

        setupRecyclerView()
        loadTasks()
        setupClickListeners()
    }

    private fun setupRecyclerView() {
        binding.rvTasks.layoutManager = LinearLayoutManager(this)
        binding.rvTasks.adapter = tasksAdapter
    }

    private fun loadTasks() {
        // Временные тестовые данные
        val testTasks = listOf(
            Task(
                id = "1",
                title = "Ремонт станка #5",
                description = "Замена подшипников, смазка механизмов",
                equipment = "Станок ЧПУ-5",
                priority = Priority.HIGH,
                status = TaskStatus.IN_PROGRESS
            ),
            Task(
                id = "2",
                title = "Проверка конвейера",
                description = "Проверить натяжение ремней, состояние роликов",
                equipment = "Конвейерная линия 2",
                priority = Priority.MEDIUM,
                status = TaskStatus.NEW
            ),
            Task(
                id = "3",
                title = "Замена фильтров",
                description = "Замена воздушных фильтров в системе вентиляции",
                equipment = "Вентиляционная система",
                priority = Priority.LOW,
                status = TaskStatus.NEW
            )
        )

        tasksAdapter.submitList(testTasks)
    }

    private fun setupClickListeners() {
        binding.fabAddIssue.setOnClickListener {
            // TODO: Открыть экран создания проблемы
        }

        binding.btnScanQr.setOnClickListener {
            // TODO: Открыть сканер QR
        }
    }
}