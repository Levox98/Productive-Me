package com.levox.productiveme.domain.repository

import com.levox.productiveme.domain.model.Task
import kotlinx.coroutines.flow.Flow

interface TaskRepository {

    suspend fun startTask(task: Task)

    fun getAllTasks(): Flow<List<Task>>

    suspend fun deleteTask(taskId: Int)

}