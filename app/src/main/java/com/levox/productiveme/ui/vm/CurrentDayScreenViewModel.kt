package com.levox.productiveme.ui.vm

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.levox.productiveme.domain.model.Task
import com.levox.productiveme.domain.repository.TaskRepository
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

class CurrentDayScreenViewModel(
    private val taskRepository: TaskRepository
) : ViewModel() {

    private val _tasks = MutableStateFlow<List<Task>>(emptyList())
    val tasks: StateFlow<List<Task>> = _tasks

    init {
        subscribeToTasks()
    }

    fun startNewTask(title: String) {
        viewModelScope.launch(Dispatchers.IO) {
            val now = System.currentTimeMillis()
            val newTask = Task(
                name = title,
                startTime = now,
                endTime = null
            )
            taskRepository.startTask(newTask)
        }
    }

    fun subscribeToTasks() {
        viewModelScope.launch {
            taskRepository.getAllTasks().collect {
                _tasks.value = it
            }
        }
    }

    fun deleteTask(task: Task) {
        viewModelScope.launch {
            taskRepository.deleteTask(task.id)
        }
    }
}