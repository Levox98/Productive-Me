package com.levox.productiveme.data.db

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import com.levox.productiveme.data.model.TaskDataEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface TasksDao {

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertTask(task: TaskDataEntity)

    @Query("DELETE FROM tasks WHERE id = :taskId")
    suspend fun deleteTask(taskId: Int)

    @Query("SELECT * FROM tasks")
    suspend fun getAll(): List<TaskDataEntity>

    @Query("SELECT * FROM tasks ORDER BY id DESC LIMIT 1")
    suspend fun getLastTask(): TaskDataEntity?

    @Query("SELECT * FROM tasks")
    fun getAllFlow(): Flow<List<TaskDataEntity>>

}
