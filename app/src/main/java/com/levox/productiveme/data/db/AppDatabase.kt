package com.levox.productiveme.data.db

import androidx.room.Database
import androidx.room.RoomDatabase
import com.levox.productiveme.data.model.TaskDataEntity

@Database(entities = [TaskDataEntity::class], version = 1)
abstract class AppDatabase : RoomDatabase() {
    abstract fun tasksDao(): TasksDao
}