package com.example.factorycontrol.presentation.screens.worker

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.example.factorycontrol.databinding.ItemTaskBinding
import com.example.factorycontrol.domain.models.Task

class TasksAdapter : ListAdapter<Task, TasksAdapter.TaskViewHolder>(TaskDiffCallback()) {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): TaskViewHolder {
        val binding = ItemTaskBinding.inflate(
            LayoutInflater.from(parent.context),
            parent,
            false
        )
        return TaskViewHolder(binding)
    }

    override fun onBindViewHolder(holder: TaskViewHolder, position: Int) {
        holder.bind(getItem(position))
    }

    inner class TaskViewHolder(private val binding: ItemTaskBinding) :
        RecyclerView.ViewHolder(binding.root) {

        fun bind(task: Task) {
            binding.apply {
                tvTaskTitle.text = task.title
                tvTaskDescription.text = task.description
                tvEquipment.text = "Оборудование: ${task.equipment}"
                tvPriority.text = "Приоритет: ${task.priority.name}"
                tvStatus.text = "Статус: ${task.status.name}"

                // Цвет приоритета
                val priorityColor = when (task.priority) {
                    com.example.factorycontrol.domain.models.Priority.HIGH ->
                        android.graphics.Color.RED
                    com.example.factorycontrol.domain.models.Priority.MEDIUM ->
                        android.graphics.Color.YELLOW
                    com.example.factorycontrol.domain.models.Priority.LOW ->
                        android.graphics.Color.GREEN
                    else -> android.graphics.Color.GRAY
                }

                viewPriorityIndicator.setBackgroundColor(priorityColor)
            }
        }
    }

    class TaskDiffCallback : DiffUtil.ItemCallback<Task>() {
        override fun areItemsTheSame(oldItem: Task, newItem: Task): Boolean {
            return oldItem.id == newItem.id
        }

        override fun areContentsTheSame(oldItem: Task, newItem: Task): Boolean {
            return oldItem == newItem
        }
    }
}