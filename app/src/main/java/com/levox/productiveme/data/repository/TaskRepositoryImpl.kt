package com.levox.productiveme.data.repository

import com.levox.productiveme.data.db.TasksDao
import com.levox.productiveme.data.mapper.toData
import com.levox.productiveme.data.mapper.toDomain
import com.levox.productiveme.domain.model.Task
import com.levox.productiveme.domain.repository.TaskRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

class TaskRepositoryImpl(val tasksDao: TasksDao) : TaskRepository {

    override suspend fun startTask(task: Task) {
        val lastTask = tasksDao.getLastTask()

        if (lastTask != null) {
            val newLastTask = lastTask.copy(endTime = task.startTime)
            tasksDao.insertTask(newLastTask)
        }

        tasksDao.insertTask(task.toData())
    }

    override fun getAllTasks(): Flow<List<Task>> = tasksDao.getAllFlow().map { it.toDomain() }

    override suspend fun deleteTask(taskId: Int) = tasksDao.deleteTask(taskId)

}
